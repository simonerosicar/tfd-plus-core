package com.tfd.plus.desktop;

import com.tfd.plus.excecao.RepositorioException;
import com.tfd.plus.modelo.Paciente;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

/** Tela de listagem: pede os dados ao controller (antes, abria conexão JDBC dentro da própria tela). */
public class TelaListarPacientes extends JFrame {

    private final PacienteController controller;
    private final DefaultTableModel modelo =
            new DefaultTableModel(new Object[]{"ID", "Nome", "CPF", "Telefone", "Cidade"}, 0);

    public TelaListarPacientes(PacienteController controller) {
        this.controller = controller;
        setTitle("Lista de Pacientes - TFD+");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);

        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnVoltar = new JButton("Voltar");
        btnAtualizar.addActionListener(e -> carregar());
        btnVoltar.addActionListener(e -> dispose());
        JPanel botoes = new JPanel();
        botoes.add(btnAtualizar);
        botoes.add(btnVoltar);
        add(botoes, BorderLayout.SOUTH);

        carregar();
    }

    private void carregar() {
        modelo.setRowCount(0);
        try {
            for (Paciente p : controller.listar()) {
                modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getCpf(), p.getTelefone(), p.getCidade()});
            }
        } catch (RepositorioException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível carregar os pacientes: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
