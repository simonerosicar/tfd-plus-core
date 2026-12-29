package com.tfd.plus.repositorio.memoria;

import com.tfd.plus.modelo.Abastecimento;
import com.tfd.plus.repositorio.AbastecimentoRepositorio;
import java.util.List;

public class AbastecimentoRepositorioMemoria implements AbastecimentoRepositorio {

    private final ArmazenamentoMemoria<Abastecimento> armazenamento =
            new ArmazenamentoMemoria<>(Abastecimento::getId, Abastecimento::setId);

    @Override
    public Abastecimento salvar(Abastecimento abastecimento) {
        return armazenamento.salvar(abastecimento);
    }

    @Override
    public List<Abastecimento> listarTodos() {
        return armazenamento.listarTodos();
    }
}
