package com.tfd.plus.servico;

import java.util.List;

/** Saída da auditoria. Hoje vai para o console; amanhã pode ir para arquivo ou tabela. */
public interface AuditoriaPaciente {

    void registrarAtualizacao(Long pacienteId, List<String> alteracoes);
}
