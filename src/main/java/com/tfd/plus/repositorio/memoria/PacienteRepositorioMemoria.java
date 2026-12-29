package com.tfd.plus.repositorio.memoria;

import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.repositorio.PacienteRepositorio;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class PacienteRepositorioMemoria implements PacienteRepositorio {

    private final ArmazenamentoMemoria<Paciente> armazenamento =
            new ArmazenamentoMemoria<>(Paciente::getId, Paciente::setId);

    @Override
    public Paciente salvar(Paciente paciente) {
        return armazenamento.salvar(paciente);
    }

    @Override
    public Optional<Paciente> buscarPorId(Long id) {
        return armazenamento.buscarPorId(id);
    }

    @Override
    public Optional<Paciente> buscarPorCns(String cns) {
        return armazenamento.listarTodos().stream()
                .filter(p -> Objects.equals(p.getCns(), cns))
                .findFirst();
    }

    @Override
    public List<Paciente> buscarPorNomeIgnorandoCaixa(String nome) {
        return armazenamento.listarTodos().stream()
                .filter(p -> p.getNome() != null && p.getNome().equalsIgnoreCase(nome))
                .toList();
    }

    @Override
    public boolean existePorNomeETelefone(String nome, String telefone) {
        return armazenamento.listarTodos().stream()
                .anyMatch(p -> Objects.equals(p.getNome(), nome) && Objects.equals(p.getTelefone(), telefone));
    }

    @Override
    public List<Paciente> listarTodos() {
        return armazenamento.listarTodos();
    }
}
