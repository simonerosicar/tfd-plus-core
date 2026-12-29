package com.tfd.plus;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.tfd.plus.modelo.NecessidadeEspecial;
import com.tfd.plus.servico.SinalizadorNecessidade;
import org.junit.jupiter.api.Test;

/** Regra do painel da frota: qual transporte o paciente precisa. Não usa banco. */
class SinalizadorNecessidadeTest {

    private final SinalizadorNecessidade sinalizador = new SinalizadorNecessidade();

    @Test
    void acamadoPrecisaDeAmbulancia() {
        assertEquals("🔴 AMBULÂNCIA", sinalizador.sinalizar(NecessidadeEspecial.ACAMADO));
    }

    @Test
    void cadeirantePrecisaDeVeiculoAdaptado() {
        assertEquals("🔵 ADAPTADO", sinalizador.sinalizar(NecessidadeEspecial.CADEIRANTE));
    }

    @Test
    void semNecessidadeInformadaEhComum() {
        assertEquals("⚪ COMUM", sinalizador.sinalizar(null));
    }
}
