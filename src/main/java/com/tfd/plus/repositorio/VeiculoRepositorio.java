package com.tfd.plus.repositorio;

import com.tfd.plus.modelo.Veiculo;
import java.util.Optional;

public interface VeiculoRepositorio {

    Veiculo salvar(Veiculo veiculo);

    Optional<Veiculo> buscarPorId(Long id);
}
