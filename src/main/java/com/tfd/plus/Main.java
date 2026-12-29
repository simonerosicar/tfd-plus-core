package com.tfd.plus;

import com.tfd.plus.teste.TestesRegrasNegocio;
import com.tfd.plus.teste.Verificador;

/**
 * Executa os testes das regras de negócio (Etapa 6 pede testes no main()).
 * Para abrir o sistema desktop com MySQL, execute com.tfd.plus.desktop.AppDesktop.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("TFD+ - testes das regras de negócio (sem banco e sem interface gráfica)");
        Verificador resultado = TestesRegrasNegocio.executar();

        System.out.println("\n==================================================");
        System.out.println("Passaram: " + resultado.passaram() + " | Falharam: " + resultado.falharam());
        System.out.println(resultado.tudoCerto() ? "RESULTADO: TUDO CERTO" : "RESULTADO: HÁ FALHAS");
        if (!resultado.tudoCerto()) {
            System.exit(1);
        }
    }
}
