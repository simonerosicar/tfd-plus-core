package com.tfd.plus.servico;

import java.util.List;

/** Mantém o formato de saída que o sistema original já imprimia no console. */
public class AuditoriaConsole implements AuditoriaPaciente {

    @Override
    public void registrarAtualizacao(Long pacienteId, List<String> alteracoes) {
        System.out.println("\n--- AUDITORIA: ATUALIZAÇÃO DE PACIENTE ---");
        System.out.println("Paciente ID: " + pacienteId);
        alteracoes.forEach(System.out::println);
        System.out.println("------------------------------------------\n");
    }
}
