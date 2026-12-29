package com.tfd.plus.repositorio;

import com.tfd.plus.modelo.Agendamento;
import com.tfd.plus.modelo.StatusAgendamento;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AgendamentoRepositorio {

    Agendamento salvar(Agendamento agendamento);

    Optional<Agendamento> buscarPorId(Long id);

    List<Agendamento> listarTodos();

    /** Agendamentos com o status dado cuja viagem sai entre os dois instantes (inclusive). */
    List<Agendamento> buscarPorStatusEViagemEntre(StatusAgendamento status,
                                                  LocalDateTime inicio, LocalDateTime fim);
}
