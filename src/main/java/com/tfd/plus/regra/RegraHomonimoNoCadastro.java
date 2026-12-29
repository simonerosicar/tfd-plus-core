package com.tfd.plus.regra;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.repositorio.PacienteRepositorio;

/** Regra original: trava de homônimos (mesmo nome) apenas na criação de um cadastro novo. */
public class RegraHomonimoNoCadastro implements RegraPaciente {

    private final PacienteRepositorio repositorio;

    public RegraHomonimoNoCadastro(PacienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void validar(Paciente atual, Paciente novo) {
        if (novo.getNome() == null || novo.getId() != null) {
            return;
        }
        if (!repositorio.buscarPorNomeIgnorandoCaixa(novo.getNome()).isEmpty()) {
            throw new RegraNegocioException("Aviso do Sistema: Já existe um paciente com o nome '" + novo.getNome()
                    + "'. Verifique o CNS e o nome da mãe para garantir que não é a mesma pessoa "
                    + "antes de criar um novo cadastro.");
        }
    }
}
