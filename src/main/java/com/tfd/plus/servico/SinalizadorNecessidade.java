package com.tfd.plus.servico;

import com.tfd.plus.modelo.NecessidadeEspecial;

/** Traduz a necessidade especial do paciente no sinal usado no painel da frota. */
public class SinalizadorNecessidade {

    public String sinalizar(NecessidadeEspecial necessidade) {
        if (necessidade == null) {
            return "⚪ COMUM";
        }
        return switch (necessidade) {
            case ACAMADO -> "🔴 AMBULÂNCIA";
            case CADEIRANTE -> "🔵 ADAPTADO";
            default -> "⚪ COMUM";
        };
    }
}
