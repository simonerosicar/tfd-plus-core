package com.tfd.plus.repositorio.memoria;

import com.tfd.plus.modelo.Agendamento;
import com.tfd.plus.modelo.StatusAgendamento;
import com.tfd.plus.repositorio.AgendamentoRepositorio;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class AgendamentoRepositorioMemoria implements AgendamentoRepositorio {

    private final ArmazenamentoMemoria<Agendamento> armazenamento =
            new ArmazenamentoMemoria<>(Agendamento::getId, Agendamento::setId);

    @Override
    public Agendamento salvar(Agendamento agendamento) {
        return armazenamento.salvar(agendamento);
    }

    @Override
    public Optional<Agendamento> buscarPorId(Long id) {
        return armazenamento.buscarPorId(id);
    }

    @Override
    public List<Agendamento> listarTodos() {
        return armazenamento.listarTodos();
    }

    @Override
    public List<Agendamento> buscarPorStatusEViagemEntre(StatusAgendamento status,
                                                         LocalDateTime inicio, LocalDateTime fim) {
        return armazenamento.listarTodos().stream()
                .filter(a -> a.getStatus() == status)
                .filter(a -> a.getViagem() != null && a.getViagem().getDataSaida() != null)
                .filter(a -> !a.getViagem().getDataSaida().isBefore(inicio)
                          && !a.getViagem().getDataSaida().isAfter(fim))
                .toList();
    }
}
