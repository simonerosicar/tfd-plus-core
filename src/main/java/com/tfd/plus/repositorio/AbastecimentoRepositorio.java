package com.tfd.plus.repositorio;

import com.tfd.plus.modelo.Abastecimento;
import java.util.List;

public interface AbastecimentoRepositorio {

    Abastecimento salvar(Abastecimento abastecimento);

    List<Abastecimento> listarTodos();
}
