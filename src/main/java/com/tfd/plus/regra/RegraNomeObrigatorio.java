package com.tfd.plus.regra;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;

/** NOVA REGRA (não existia no código original): todo paciente precisa ter nome. */
public class RegraNomeObrigatorio implements RegraPaciente {

    @Override
    public void validar(Paciente atual, Paciente novo) {
        if (novo.getNome() == null || novo.getNome().isBlank()) {
            throw new RegraNegocioException("Informe o nome do paciente.");
        }
    }
}
