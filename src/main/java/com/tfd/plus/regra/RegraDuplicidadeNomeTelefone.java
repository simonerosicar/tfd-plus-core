package com.tfd.plus.regra;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.repositorio.PacienteRepositorio;

/**
 * Regra original da edição: não permitir que nome + telefone passem a coincidir com os de
 * outro cadastro. Só é verificada quando nome ou telefone realmente mudaram.
 */
public class RegraDuplicidadeNomeTelefone implements RegraPaciente {

    private final PacienteRepositorio repositorio;

    public RegraDuplicidadeNomeTelefone(PacienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void validar(Paciente atual, Paciente novo) {
        boolean duplicado = repositorio.existePorNomeETelefone(novo.getNome(), novo.getTelefone());
        boolean mudou = mudou(atual.getNome(), novo.getNome()) || mudou(atual.getTelefone(), novo.getTelefone());

        if (duplicado && mudou) {
            throw new RegraNegocioException("Aviso do Sistema: Já existe outro paciente com esses mesmos dados "
                    + "(Nome e Telefone). Operação cancelada para evitar duplicação.");
        }
    }

    /** Valor antigo nulo conta como "mudou" (mesmo comportamento do código original). */
    private boolean mudou(String antigo, String novo) {
        return antigo == null || !antigo.equals(novo);
    }
}
