package com.tfd.plus.repositorio.memoria;

import com.tfd.plus.modelo.Viagem;
import com.tfd.plus.repositorio.ViagemRepositorio;
import java.util.Optional;

public class ViagemRepositorioMemoria implements ViagemRepositorio {

    private final ArmazenamentoMemoria<Viagem> armazenamento =
            new ArmazenamentoMemoria<>(Viagem::getId, Viagem::setId);

    @Override
    public Viagem salvar(Viagem viagem) {
        return armazenamento.salvar(viagem);
    }

    @Override
    public Optional<Viagem> buscarPorId(Long id) {
        return armazenamento.buscarPorId(id);
    }
}
