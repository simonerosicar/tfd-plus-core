package com.tfd.plus.servico;

/** Uma linha do painel da frota (substitui o Map&lt;String,Object&gt; que o controller montava). */
public record LinhaPainelFrota(String paciente, String pontoReferencia, String local, String ajuda) { }
