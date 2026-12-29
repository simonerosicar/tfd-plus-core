package com.tfd.plus.servico;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.regra.RegraCnsUnico;
import com.tfd.plus.regra.RegraDuplicidadeNomeTelefone;
import com.tfd.plus.regra.RegraHomonimoNoCadastro;
import com.tfd.plus.regra.RegraNomeObrigatorio;
import com.tfd.plus.regra.RegraPaciente;
import com.tfd.plus.repositorio.PacienteRepositorio;
import java.util.List;

/**
 * Casos de uso de paciente. Orquestra: aplica as regras, grava e audita.
 * Não conhece Swing, JDBC nem HTTP, então serve igual no desktop e no futuro sistema web.
 */
public class PacienteService {

    private final PacienteRepositorio repositorio;
    private final List<RegraPaciente> regrasDeCadastro;
    private final List<RegraPaciente> regrasDeAtualizacao;
    private final ComparadorPaciente comparador;
    private final AuditoriaPaciente auditoria;

    /** Construtor com as regras padrão do TFD+. */
    public PacienteService(PacienteRepositorio repositorio, AuditoriaPaciente auditoria) {
        this(repositorio,
                List.of(new RegraNomeObrigatorio(),
                        new RegraCnsUnico(repositorio),
                        new RegraHomonimoNoCadastro(repositorio)),
                List.of(new RegraDuplicidadeNomeTelefone(repositorio)),
                new ComparadorPaciente(),
                auditoria);
    }

    public PacienteService(PacienteRepositorio repositorio,
                           List<RegraPaciente> regrasDeCadastro,
                           List<RegraPaciente> regrasDeAtualizacao,
                           ComparadorPaciente comparador,
                           AuditoriaPaciente auditoria) {
        this.repositorio = repositorio;
        this.regrasDeCadastro = regrasDeCadastro;
        this.regrasDeAtualizacao = regrasDeAtualizacao;
        this.comparador = comparador;
        this.auditoria = auditoria;
    }

    public Paciente salvarPaciente(Paciente paciente) {
        aplicar(regrasDeCadastro, null, paciente);
        return repositorio.salvar(paciente);
    }

    public Paciente atualizarPaciente(Long id, Paciente dadosAtualizados) {
        Paciente existente = repositorio.buscarPorId(id)
                .orElseThrow(() -> new RegraNegocioException("Aviso: Paciente não encontrado com o ID " + id));

        Paciente estadoAnterior = new Paciente(existente);
        aplicar(regrasDeAtualizacao, estadoAnterior, dadosAtualizados);

        copiarCamposEditaveis(dadosAtualizados, existente);
        auditoria.registrarAtualizacao(id, comparador.descreverAlteracoes(estadoAnterior, existente));
        return repositorio.salvar(existente);
    }

    public List<Paciente> listarTodos() {
        return repositorio.listarTodos();
    }

    private void aplicar(List<RegraPaciente> regras, Paciente atual, Paciente novo) {
        for (RegraPaciente regra : regras) {
            regra.validar(atual, novo);
        }
    }

    /** Mesmos quatro campos que o sistema original atualizava. */
    private void copiarCamposEditaveis(Paciente origem, Paciente destino) {
        destino.setNome(origem.getNome());
        destino.setTelefone(origem.getTelefone());
        destino.setCns(origem.getCns());
        destino.setNecessidadeEspecial(origem.getNecessidadeEspecial());
    }
}
