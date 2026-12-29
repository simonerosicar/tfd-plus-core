package com.tfd.plus.servico;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Agendamento;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.modelo.StatusAgendamento;
import com.tfd.plus.modelo.Viagem;
import com.tfd.plus.repositorio.AgendamentoRepositorio;
import com.tfd.plus.repositorio.ViagemRepositorio;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class AgendamentoService {

    private final AgendamentoRepositorio repositorio;
    private final ViagemRepositorio viagemRepositorio;
    private final SinalizadorNecessidade sinalizador;
    private final Clock relogio;

    public AgendamentoService(AgendamentoRepositorio repositorio, ViagemRepositorio viagemRepositorio,
                              SinalizadorNecessidade sinalizador, Clock relogio) {
        this.repositorio = repositorio;
        this.viagemRepositorio = viagemRepositorio;
        this.sinalizador = sinalizador;
        this.relogio = relogio;
    }

    public Agendamento salvar(Agendamento agendamento) {
        return repositorio.salvar(agendamento);
    }

    public Agendamento vincularViagem(Long agendamentoId, Long viagemId) {
        Agendamento agendamento = buscar(agendamentoId);
        Viagem viagem = viagemRepositorio.buscarPorId(viagemId)
                .orElseThrow(() -> new RegraNegocioException("Aviso: Viagem não encontrada com o ID " + viagemId));
        agendamento.setViagem(viagem);
        return repositorio.salvar(agendamento);
    }

    public Agendamento atualizar(Long id, Agendamento novo) {
        Agendamento antigo = buscar(id);
        antigo.setNomeAcompanhante(novo.getNomeAcompanhante());
        antigo.setCpfAcompanhante(novo.getCpfAcompanhante());
        antigo.setUnidadeExecutante(novo.getUnidadeExecutante());
        antigo.setProcedimento(novo.getProcedimento());
        antigo.setDataHoraExame(novo.getDataHoraExame());
        antigo.setStatus(novo.getStatus());
        return repositorio.salvar(antigo);
    }

    /** "AvisoMais": confirma que a pessoa recebeu o recado. */
    public Agendamento marcarComoAvisado(Long id) {
        Agendamento agendamento = buscar(id);
        agendamento.setStatus(StatusAgendamento.AVISADO);
        return repositorio.salvar(agendamento);
    }

    /** Quem viaja AMANHÃ e ainda não foi avisado. */
    public List<Agendamento> pendentesDeAvisoParaAmanha() {
        LocalDate amanha = LocalDate.now(relogio).plusDays(1);
        LocalDateTime inicio = amanha.atStartOfDay();
        LocalDateTime fim = amanha.atTime(23, 59, 59);
        return repositorio.buscarPorStatusEViagemEntre(StatusAgendamento.PENDENTE, inicio, fim);
    }

    public List<LinhaPainelFrota> painelDaFrota() {
        return repositorio.listarTodos().stream().map(this::paraLinha).toList();
    }

    private LinhaPainelFrota paraLinha(Agendamento agendamento) {
        Paciente paciente = agendamento.getPaciente();
        if (paciente == null) {
            return new LinhaPainelFrota("SEM PACIENTE", "N/A", agendamento.getUnidadeExecutante(),
                    sinalizador.sinalizar(null));
        }
        return new LinhaPainelFrota(paciente.getNome(), paciente.getPontoReferencia(),
                agendamento.getUnidadeExecutante(), sinalizador.sinalizar(paciente.getNecessidadeEspecial()));
    }

    private Agendamento buscar(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RegraNegocioException("Aviso: Agendamento não encontrado!"));
    }
}
