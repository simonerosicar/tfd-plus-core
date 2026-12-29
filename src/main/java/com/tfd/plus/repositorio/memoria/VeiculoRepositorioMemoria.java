package com.tfd.plus.repositorio.memoria;

import com.tfd.plus.modelo.Veiculo;
import com.tfd.plus.repositorio.VeiculoRepositorio;
import java.util.Optional;

public class VeiculoRepositorioMemoria implements VeiculoRepositorio {

    private final ArmazenamentoMemoria<Veiculo> armazenamento =
            new ArmazenamentoMemoria<>(Veiculo::getId, Veiculo::setId);

    @Override
    public Veiculo salvar(Veiculo veiculo) {
        return armazenamento.salvar(veiculo);
    }

    @Override
    public Optional<Veiculo> buscarPorId(Long id) {
        return armazenamento.buscarPorId(id);
    }
}
