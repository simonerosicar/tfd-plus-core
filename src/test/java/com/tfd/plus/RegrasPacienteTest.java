package com.tfd.plus;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.regra.RegraCnsUnico;
import com.tfd.plus.regra.RegraNomeObrigatorio;
import com.tfd.plus.repositorio.memoria.PacienteRepositorioMemoria;
import org.junit.jupiter.api.Test;

/** Regras de cadastro de paciente, testadas com repositório em memória (sem MySQL). */
class RegrasPacienteTest {

    private static Paciente paciente(String nome, String cns) {
        Paciente p = new Paciente();
        p.setNome(nome);
        p.setCns(cns);
        return p;
    }

    @Test
    void nomeEmBrancoEhRecusado() {
        assertThrows(RegraNegocioException.class,
                () -> new RegraNomeObrigatorio().validar(null, paciente("   ", null)));
    }

    @Test
    void cnsJaCadastradoEhRecusado() {
        PacienteRepositorioMemoria repositorio = new PacienteRepositorioMemoria();
        repositorio.salvar(paciente("Maria", "700000000000001"));

        assertThrows(RegraNegocioException.class,
                () -> new RegraCnsUnico(repositorio).validar(null, paciente("Ana", "700000000000001")));
    }

    @Test
    void cnsNovoEhAceito() {
        PacienteRepositorioMemoria repositorio = new PacienteRepositorioMemoria();

        assertDoesNotThrow(
                () -> new RegraCnsUnico(repositorio).validar(null, paciente("Ana", "700000000000002")));
    }
}
