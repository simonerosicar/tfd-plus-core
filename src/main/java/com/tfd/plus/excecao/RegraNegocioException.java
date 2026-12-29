package com.tfd.plus.excecao;

/**
 * Violação de uma regra de negócio (ex.: CNS duplicado). A mensagem é pensada para ser
 * exibida ao usuário, seja numa tela Swing ou, futuramente, numa resposta HTTP 400.
 */
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
