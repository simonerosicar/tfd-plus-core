package com.tfd.plus.desktop;

/** Resposta simples que o controller devolve para a tela mostrar ao usuário. */
public record ResultadoOperacao(boolean sucesso, String mensagem) { }
