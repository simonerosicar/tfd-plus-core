package com.tfd.plus.repositorio;

import com.tfd.plus.modelo.Paciente;
import java.util.List;
import java.util.Optional;

/** Contrato de persistência de pacientes. Os serviços dependem desta interface, nunca de JDBC. */
public interface PacienteRepositorio {

    /** Insere (id nulo) ou atualiza (id preenchido). Devolve o paciente com o id definido. */
    Paciente salvar(Paciente paciente);

    Optional<Paciente> buscarPorId(Long id);

    Optional<Paciente> buscarPorCns(String cns);

    /** Busca por nome exato, ignorando maiúsculas/minúsculas. */
    List<Paciente> buscarPorNomeIgnorandoCaixa(String nome);

    boolean existePorNomeETelefone(String nome, String telefone);

    List<Paciente> listarTodos();
}
