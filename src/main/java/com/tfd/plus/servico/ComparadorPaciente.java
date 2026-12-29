package com.tfd.plus.servico;

import com.tfd.plus.modelo.Paciente;
import java.util.ArrayList;
import java.util.List;

/** Calcula o que mudou entre dois estados do paciente (lógica pura, fácil de testar). */
public class ComparadorPaciente {

    public List<String> descreverAlteracoes(Paciente antes, Paciente depois) {
        List<String> alteracoes = new ArrayList<>();
        if (antes.getNome() != null && !antes.getNome().equals(depois.getNome())) {
            alteracoes.add("NOME alterado: " + antes.getNome() + " -> " + depois.getNome());
        }
        if (antes.getTelefone() != null && !antes.getTelefone().equals(depois.getTelefone())) {
            alteracoes.add("TELEFONE alterado: " + antes.getTelefone() + " -> " + depois.getTelefone());
        }
        return alteracoes;
    }
}
