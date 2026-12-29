package com.tfd.plus.repositorio;

import com.tfd.plus.modelo.Viagem;
import java.util.Optional;

public interface ViagemRepositorio {

    Viagem salvar(Viagem viagem);

    Optional<Viagem> buscarPorId(Long id);
}
