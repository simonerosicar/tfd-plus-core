package com.tfd.plus.teste;

import static com.tfd.plus.teste.Verificador.igual;
import static com.tfd.plus.teste.Verificador.lanca;
import static com.tfd.plus.teste.Verificador.verdadeiro;

import com.tfd.plus.desktop.PacienteController;
import com.tfd.plus.desktop.ResultadoOperacao;
import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.excecao.RepositorioException;
import com.tfd.plus.modelo.Abastecimento;
import com.tfd.plus.modelo.Agendamento;
import com.tfd.plus.modelo.NecessidadeEspecial;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.modelo.StatusAgendamento;
import com.tfd.plus.modelo.Veiculo;
import com.tfd.plus.modelo.Viagem;
import com.tfd.plus.repositorio.memoria.AbastecimentoRepositorioMemoria;
import com.tfd.plus.repositorio.memoria.AgendamentoRepositorioMemoria;
import com.tfd.plus.repositorio.memoria.PacienteRepositorioMemoria;
import com.tfd.plus.repositorio.memoria.VeiculoRepositorioMemoria;
import com.tfd.plus.repositorio.memoria.ViagemRepositorioMemoria;
import com.tfd.plus.servico.AbastecimentoService;
import com.tfd.plus.servico.AgendamentoService;
import com.tfd.plus.servico.AuditoriaPaciente;
import com.tfd.plus.servico.PacienteService;
import com.tfd.plus.servico.SinalizadorNecessidade;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/**
 * Testes das regras de negócio. Rodam só com repositórios em memória: não precisam de MySQL
 * nem de interface gráfica, justamente porque as regras foram separadas da view e do banco.
 */
public class TestesRegrasNegocio {

    /** Auditoria que guarda as mensagens na memória para podermos conferi-las. */
    static class AuditoriaEmMemoria implements AuditoriaPaciente {
        final List<String> linhas = new ArrayList<>();

        @Override
        public void registrarAtualizacao(Long pacienteId, List<String> alteracoes) {
            linhas.addAll(alteracoes);
        }
    }

    // "Hoje" fixo: 20/12/2026 10:00 em São Paulo, então "amanhã" é 21/12/2026.
    private static final Clock RELOGIO_FIXO = Clock.fixed(
            Instant.parse("2026-12-20T13:00:00Z"), ZoneId.of("America/Sao_Paulo"));

    public static Verificador executar() {
        Verificador v = new Verificador();
        testarPacientes(v);
        testarSinalizador(v);
        testarAgendamentos(v);
        testarAbastecimento(v);
        testarController(v);
        return v;
    }

    // ------------------------------------------------------------------ paciente

    private static Paciente novo(String nome, String cns, String telefone) {
        Paciente p = new Paciente();
        p.setNome(nome);
        p.setCns(cns);
        p.setTelefone(telefone);
        p.setCidade("Içara");
        return p;
    }

    private static void testarPacientes(Verificador v) {
        System.out.println("\n== Pacientes ==");

        v.teste("cadastra paciente válido e gera id", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            Paciente salvo = s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            verdadeiro(salvo.getId() != null, "id deve ser gerado");
            igual(1, s.listarTodos().size(), "quantidade de pacientes");
        });

        v.teste("paciente novo começa ativo e sem necessidade especial", () -> {
            Paciente p = new Paciente();
            verdadeiro(p.isAtivo(), "ativo por padrão");
            igual(NecessidadeEspecial.NENHUMA, p.getNecessidadeEspecial(), "necessidade padrão");
        });

        v.teste("bloqueia CNS duplicado", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            String msg = lanca(RegraNegocioException.class,
                    () -> s.salvarPaciente(novo("Joana Souza", "700000000000001", "48999990002")));
            verdadeiro(msg.contains("cartão SUS (CNS) já está cadastrado"), "mensagem de CNS: " + msg);
        });

        v.teste("permite regravar o próprio paciente com o mesmo CNS", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            Paciente salvo = s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            s.salvarPaciente(salvo);
            igual(1, s.listarTodos().size(), "continua com 1 paciente");
        });

        v.teste("bloqueia homônimo (ignorando maiúsculas) no cadastro novo", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            String msg = lanca(RegraNegocioException.class,
                    () -> s.salvarPaciente(novo("MARIA SILVA", "700000000000009", "48999990009")));
            verdadeiro(msg.contains("Já existe um paciente com o nome 'MARIA SILVA'"), "mensagem de homônimo: " + msg);
        });

        v.teste("nome é obrigatório (regra nova)", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            igual("Informe o nome do paciente.", lanca(RegraNegocioException.class,
                    () -> s.salvarPaciente(novo("   ", null, null))), "mensagem");
        });

        v.teste("atualizar altera nome, telefone, CNS e necessidade, e preserva a cidade", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            Paciente salvo = s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            Paciente dados = novo("Maria S. Santos", "700000000000002", "48999990003");
            dados.setNecessidadeEspecial(NecessidadeEspecial.CADEIRANTE);
            dados.setCidade("OUTRA CIDADE");
            Paciente r = s.atualizarPaciente(salvo.getId(), dados);
            igual("Maria S. Santos", r.getNome(), "nome");
            igual("48999990003", r.getTelefone(), "telefone");
            igual("700000000000002", r.getCns(), "cns");
            igual(NecessidadeEspecial.CADEIRANTE, r.getNecessidadeEspecial(), "necessidade");
            igual("Içara", r.getCidade(), "cidade não é editável (comportamento original)");
        });

        v.teste("atualizar registra na auditoria o que mudou", () -> {
            AuditoriaEmMemoria auditoria = new AuditoriaEmMemoria();
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), auditoria);
            Paciente salvo = s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            s.atualizarPaciente(salvo.getId(), novo("Maria Santos", "700000000000001", "48999990003"));
            igual(List.of("NOME alterado: Maria Silva -> Maria Santos",
                          "TELEFONE alterado: 48999990001 -> 48999990003"), auditoria.linhas, "linhas de auditoria");
        });

        v.teste("atualizar sem mudar nome/telefone não gera linhas de auditoria", () -> {
            AuditoriaEmMemoria auditoria = new AuditoriaEmMemoria();
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), auditoria);
            Paciente salvo = s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            s.atualizarPaciente(salvo.getId(), novo("Maria Silva", "700000000000001", "48999990001"));
            verdadeiro(auditoria.linhas.isEmpty(), "auditoria deveria estar vazia");
        });

        v.teste("atualizar bloqueia nome+telefone que já pertencem a outro paciente", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            s.salvarPaciente(novo("Maria Silva", "700000000000001", "48999990001"));
            Paciente joana = s.salvarPaciente(novo("Joana Souza", "700000000000002", "48999990002"));
            String msg = lanca(RegraNegocioException.class, () ->
                    s.atualizarPaciente(joana.getId(), novo("Maria Silva", "700000000000002", "48999990001")));
            verdadeiro(msg.contains("(Nome e Telefone)"), "mensagem de duplicidade: " + msg);
        });

        v.teste("atualizar paciente inexistente informa o ID", () -> {
            PacienteService s = new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria());
            igual("Aviso: Paciente não encontrado com o ID 99", lanca(RegraNegocioException.class,
                    () -> s.atualizarPaciente(99L, novo("X", null, null))), "mensagem");
        });
    }

    // ------------------------------------------------------------------ sinalizador

    private static void testarSinalizador(Verificador v) {
        System.out.println("\n== Sinalizador de necessidade especial ==");
        SinalizadorNecessidade sinal = new SinalizadorNecessidade();

        v.teste("ACAMADO -> ambulância; CADEIRANTE -> adaptado", () -> {
            igual("🔴 AMBULÂNCIA", sinal.sinalizar(NecessidadeEspecial.ACAMADO), "acamado");
            igual("🔵 ADAPTADO", sinal.sinalizar(NecessidadeEspecial.CADEIRANTE), "cadeirante");
        });

        v.teste("demais casos (e nulo) -> comum", () -> {
            igual("⚪ COMUM", sinal.sinalizar(NecessidadeEspecial.NENHUMA), "nenhuma");
            igual("⚪ COMUM", sinal.sinalizar(NecessidadeEspecial.SURDEZ_LIBRAS), "libras");
            igual("⚪ COMUM", sinal.sinalizar(null), "nulo não pode quebrar");
        });
    }

    // ------------------------------------------------------------------ agendamento

    private static AgendamentoService novoServicoAgendamento(AgendamentoRepositorioMemoria ags,
                                                             ViagemRepositorioMemoria viagens) {
        return new AgendamentoService(ags, viagens, new SinalizadorNecessidade(), RELOGIO_FIXO);
    }

    private static Agendamento agendamentoComViagemEm(AgendamentoService s, ViagemRepositorioMemoria viagens,
                                                      LocalDateTime saida, StatusAgendamento status) {
        Viagem viagem = new Viagem();
        viagem.setDestino("Florianópolis");
        viagem.setDataSaida(saida);
        viagens.salvar(viagem);
        Agendamento ag = new Agendamento();
        ag.setViagem(viagem);
        ag.setStatus(status);
        return s.salvar(ag);
    }

    private static void testarAgendamentos(Verificador v) {
        System.out.println("\n== Agendamentos ==");

        v.teste("marcarComoAvisado muda o status para AVISADO", () -> {
            AgendamentoService s = novoServicoAgendamento(new AgendamentoRepositorioMemoria(), new ViagemRepositorioMemoria());
            Agendamento ag = s.salvar(new Agendamento());
            igual(StatusAgendamento.PENDENTE, ag.getStatus(), "status inicial");
            igual(StatusAgendamento.AVISADO, s.marcarComoAvisado(ag.getId()).getStatus(), "status após avisar");
        });

        v.teste("marcarComoAvisado em agendamento inexistente dá erro de negócio", () -> {
            AgendamentoService s = novoServicoAgendamento(new AgendamentoRepositorioMemoria(), new ViagemRepositorioMemoria());
            igual("Aviso: Agendamento não encontrado!", lanca(RegraNegocioException.class,
                    () -> s.marcarComoAvisado(42L)), "mensagem");
        });

        v.teste("pendentes de aviso: só PENDENTE com viagem amanhã (21/12/2026)", () -> {
            ViagemRepositorioMemoria viagens = new ViagemRepositorioMemoria();
            AgendamentoService s = novoServicoAgendamento(new AgendamentoRepositorioMemoria(), viagens);
            Agendamento amanhaManha = agendamentoComViagemEm(s, viagens, LocalDateTime.of(2026, 12, 21, 0, 0, 0), StatusAgendamento.PENDENTE);
            Agendamento amanhaFimDoDia = agendamentoComViagemEm(s, viagens, LocalDateTime.of(2026, 12, 21, 23, 59, 59), StatusAgendamento.PENDENTE);
            agendamentoComViagemEm(s, viagens, LocalDateTime.of(2026, 12, 21, 8, 0), StatusAgendamento.AVISADO);
            agendamentoComViagemEm(s, viagens, LocalDateTime.of(2026, 12, 22, 0, 0), StatusAgendamento.PENDENTE);
            agendamentoComViagemEm(s, viagens, LocalDateTime.of(2026, 12, 20, 23, 59, 59), StatusAgendamento.PENDENTE);
            s.salvar(new Agendamento()); // sem viagem
            List<Long> ids = s.pendentesDeAvisoParaAmanha().stream().map(Agendamento::getId).toList();
            igual(List.of(amanhaManha.getId(), amanhaFimDoDia.getId()), ids, "ids dos pendentes");
        });

        v.teste("vincularViagem liga a viagem; viagem inexistente dá erro", () -> {
            ViagemRepositorioMemoria viagens = new ViagemRepositorioMemoria();
            AgendamentoService s = novoServicoAgendamento(new AgendamentoRepositorioMemoria(), viagens);
            Agendamento ag = s.salvar(new Agendamento());
            Viagem viagem = viagens.salvar(new Viagem());
            igual(viagem.getId(), s.vincularViagem(ag.getId(), viagem.getId()).getViagem().getId(), "viagem vinculada");
            verdadeiro(lanca(RegraNegocioException.class, () -> s.vincularViagem(ag.getId(), 77L))
                    .contains("Viagem não encontrada"), "mensagem de viagem inexistente");
        });

        v.teste("atualizar agendamento troca acompanhante e status", () -> {
            AgendamentoService s = novoServicoAgendamento(new AgendamentoRepositorioMemoria(), new ViagemRepositorioMemoria());
            Agendamento ag = s.salvar(new Agendamento());
            Agendamento novo = new Agendamento();
            novo.setNomeAcompanhante("José");
            novo.setStatus(StatusAgendamento.CONFIRMADO);
            Agendamento r = s.atualizar(ag.getId(), novo);
            igual("José", r.getNomeAcompanhante(), "acompanhante");
            igual(StatusAgendamento.CONFIRMADO, r.getStatus(), "status");
        });

        v.teste("painel da frota sinaliza o paciente e não quebra sem paciente (bug do original)", () -> {
            AgendamentoService s = novoServicoAgendamento(new AgendamentoRepositorioMemoria(), new ViagemRepositorioMemoria());
            Paciente jose = novo("Senhor José", null, null);
            jose.setNecessidadeEspecial(NecessidadeEspecial.ACAMADO);
            jose.setPontoReferencia("Perto da praça");
            Agendamento comPaciente = new Agendamento();
            comPaciente.setPaciente(jose);
            comPaciente.setUnidadeExecutante("Hospital Regional");
            s.salvar(comPaciente);
            s.salvar(new Agendamento());
            var painel = s.painelDaFrota();
            igual(2, painel.size(), "linhas");
            igual("🔴 AMBULÂNCIA", painel.get(0).ajuda(), "sinal do acamado");
            igual("Senhor José", painel.get(0).paciente(), "nome");
            igual("SEM PACIENTE", painel.get(1).paciente(), "agendamento sem paciente");
            igual("⚪ COMUM", painel.get(1).ajuda(), "sinal padrão");
        });
    }

    // ------------------------------------------------------------------ abastecimento

    private static void testarAbastecimento(Verificador v) {
        System.out.println("\n== Abastecimento ==");

        v.teste("registrar atualiza o KM atual do veículo", () -> {
            VeiculoRepositorioMemoria veiculos = new VeiculoRepositorioMemoria();
            AbastecimentoRepositorioMemoria abastecimentos = new AbastecimentoRepositorioMemoria();
            AbastecimentoService s = new AbastecimentoService(abastecimentos, veiculos);
            Veiculo van = new Veiculo();
            van.setModelo("Van");
            van.setKmAtual(1000);
            veiculos.salvar(van);
            Abastecimento a = new Abastecimento();
            a.setVeiculo(van);
            a.setKmNoAbastecimento(1250.5);
            a.setLitros(40.0);
            Abastecimento salvo = s.registrar(a);
            verdadeiro(salvo.getId() != null, "abastecimento salvo com id");
            igual(1250.5, veiculos.buscarPorId(van.getId()).orElseThrow().getKmAtual(), "km atual do veículo");
        });

        v.teste("registrar sem veículo ou sem KM dá erro de negócio (antes: NullPointerException)", () -> {
            AbastecimentoService s = new AbastecimentoService(new AbastecimentoRepositorioMemoria(), new VeiculoRepositorioMemoria());
            Abastecimento semVeiculo = new Abastecimento();
            semVeiculo.setKmNoAbastecimento(10.0);
            igual("Informe o veículo abastecido.", lanca(RegraNegocioException.class, () -> s.registrar(semVeiculo)), "sem veículo");
            Abastecimento semKm = new Abastecimento();
            semKm.setVeiculo(new Veiculo());
            verdadeiro(lanca(RegraNegocioException.class, () -> s.registrar(semKm)).contains("KM"), "sem km");
        });
    }

    // ------------------------------------------------------------------ controller (camada de tela)

    private static void testarController(Verificador v) {
        System.out.println("\n== Controller da interface desktop (sem abrir janela) ==");

        v.teste("cadastrar com sucesso devolve mensagem para a tela", () -> {
            PacienteController c = new PacienteController(new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria()));
            ResultadoOperacao r = c.cadastrar("Maria Silva", "111", "700000000000001", "48999990001", "Içara");
            verdadeiro(r.sucesso(), "deveria ter sucesso");
            igual("Paciente salvo com sucesso!", r.mensagem(), "mensagem");
            igual(1, c.listar().size(), "listagem");
        });

        v.teste("CNS em branco vira nulo: dois pacientes sem CNS podem coexistir", () -> {
            PacienteController c = new PacienteController(new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria()));
            verdadeiro(c.cadastrar("Maria Silva", "", "", "", "").sucesso(), "primeiro");
            verdadeiro(c.cadastrar("Joana Souza", "", "  ", "", "").sucesso(), "segundo");
        });

        v.teste("regra violada vira mensagem de erro (sucesso = false)", () -> {
            PacienteController c = new PacienteController(new PacienteService(new PacienteRepositorioMemoria(), new AuditoriaEmMemoria()));
            c.cadastrar("Maria Silva", "", "700000000000001", "", "");
            ResultadoOperacao r = c.cadastrar("Outra Pessoa", "", "700000000000001", "", "");
            verdadeiro(!r.sucesso(), "deveria falhar");
            verdadeiro(r.mensagem().contains("CNS"), "mensagem: " + r.mensagem());
        });

        v.teste("falha de banco NÃO é mostrada como sucesso (bug do original)", () -> {
            var repositorioQuebrado = new PacienteRepositorioMemoria() {
                @Override
                public Paciente salvar(Paciente paciente) {
                    throw new RepositorioException("Erro ao salvar paciente.", new RuntimeException("banco fora do ar"));
                }
            };
            PacienteController c = new PacienteController(new PacienteService(repositorioQuebrado, new AuditoriaEmMemoria()));
            ResultadoOperacao r = c.cadastrar("Maria Silva", "", "", "", "");
            verdadeiro(!r.sucesso(), "deveria falhar");
            verdadeiro(r.mensagem().startsWith("Erro de banco de dados"), "mensagem: " + r.mensagem());
        });
    }
}
