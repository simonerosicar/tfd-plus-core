package com.tfd.plus.servico;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Abastecimento;
import com.tfd.plus.modelo.Veiculo;
import com.tfd.plus.repositorio.AbastecimentoRepositorio;
import com.tfd.plus.repositorio.VeiculoRepositorio;

public class AbastecimentoService {

    private final AbastecimentoRepositorio repositorio;
    private final VeiculoRepositorio veiculoRepositorio;

    public AbastecimentoService(AbastecimentoRepositorio repositorio, VeiculoRepositorio veiculoRepositorio) {
        this.repositorio = repositorio;
        this.veiculoRepositorio = veiculoRepositorio;
    }

    /** Registra o abastecimento e atualiza o KM atual do veículo automaticamente. */
    public Abastecimento registrar(Abastecimento abastecimento) {
        Veiculo veiculo = abastecimento.getVeiculo();
        if (veiculo == null) {
            throw new RegraNegocioException("Informe o veículo abastecido.");
        }
        if (abastecimento.getKmNoAbastecimento() == null) {
            throw new RegraNegocioException("Informe o KM do veículo no momento do abastecimento.");
        }
        veiculo.setKmAtual(abastecimento.getKmNoAbastecimento());
        veiculoRepositorio.salvar(veiculo);
        return repositorio.salvar(abastecimento);
    }
}
