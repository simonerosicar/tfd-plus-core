package com.tfd.plus.teste;

import java.util.Objects;

/** Mini-framework de testes para rodar no main() (a Etapa 7 troca isto por JUnit). */
public class Verificador {

    private int passaram = 0;
    private int falharam = 0;

    public void teste(String nome, Runnable corpo) {
        try {
            corpo.run();
            passaram++;
            System.out.println("[PASSOU] " + nome);
        } catch (AssertionError e) {
            falharam++;
            System.out.println("[FALHOU] " + nome + " -> " + e.getMessage());
        } catch (Exception e) {
            falharam++;
            System.out.println("[ERRO]   " + nome + " -> " + e);
        }
    }

    public static void igual(Object esperado, Object atual, String descricao) {
        if (!Objects.equals(esperado, atual)) {
            throw new AssertionError(descricao + ": esperado <" + esperado + "> mas veio <" + atual + ">");
        }
    }

    public static void verdadeiro(boolean condicao, String descricao) {
        if (!condicao) {
            throw new AssertionError(descricao);
        }
    }

    /** Exige que o trecho lance a exceção indicada e devolve a mensagem dela. */
    public static String lanca(Class<? extends RuntimeException> tipo, Runnable trecho) {
        try {
            trecho.run();
        } catch (RuntimeException e) {
            if (tipo.isInstance(e)) {
                return e.getMessage();
            }
            throw new AssertionError("lançou " + e.getClass().getSimpleName() + " em vez de " + tipo.getSimpleName());
        }
        throw new AssertionError("deveria lançar " + tipo.getSimpleName() + " mas terminou sem erro");
    }

    public int passaram() { return passaram; }

    public int falharam() { return falharam; }

    public boolean tudoCerto() { return falharam == 0; }
}
