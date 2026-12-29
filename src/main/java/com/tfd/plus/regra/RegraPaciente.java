package com.tfd.plus.regra;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;

/**
 * Uma regra de validação de paciente (padrão Strategy). Cada regra fica numa classe própria:
 * para criar uma regra nova basta escrever outra classe e registrá-la, sem mexer no serviço.
 */
public interface RegraPaciente {

    /**
     * @param atual estado já gravado do paciente; {@code null} num cadastro novo
     * @param novo  dados que se pretende gravar
     * @throws RegraNegocioException se a regra for violada
     */
    void validar(Paciente atual, Paciente novo);
}
