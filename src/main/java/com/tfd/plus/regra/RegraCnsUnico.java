package com.tfd.plus.regra;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.repositorio.PacienteRepositorio;
import java.util.Optional;

/** Regra original: bloqueio de CNS (cartão SUS) duplicado. */
public class RegraCnsUnico implements RegraPaciente {

    private final PacienteRepositorio repositorio;

    public RegraCnsUnico(PacienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void validar(Paciente atual, Paciente novo) {
        if (novo.getCns() == null) {
            return;
        }
        Optional<Paciente> existente = repositorio.buscarPorCns(novo.getCns());
        if (existente.isPresent() && !existente.get().getId().equals(novo.getId())) {
            throw new RegraNegocioException("Olá! Este número de cartão SUS (CNS) já está cadastrado no sistema. "
                    + "Por favor, pesquise pelo paciente para evitar cadastros duplicados.");
        }
    }
}
