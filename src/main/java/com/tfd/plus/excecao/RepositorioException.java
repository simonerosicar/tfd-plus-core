package com.tfd.plus.excecao;

/** Falha técnica de acesso a dados (ex.: banco fora do ar). Não é uma regra de negócio. */
public class RepositorioException extends RuntimeException {

    public RepositorioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
