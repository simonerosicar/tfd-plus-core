package com.tfd.plus.desktop;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

/** Tela de cadastro: só monta componentes e repassa os cliques para o controller. */
public class TelaCadastroPaciente extends JFrame {

    private final PacienteController controller;
    private final JTextField txtNome = new JTextField(25);
    private final JTextField txtCpf = new JTextField(25);
    private final JTextField txtCns = new JTextField(25);
    private final JTextField txtTelefone = new JTextField(25);
    private final JTextField txtCidade = new JTextField(25);

    public TelaCadastroPaciente(PacienteController controller) {
        this.controller = controller;
        setTitle("TFD+ Cadastro de Paciente");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setContentPane(montarPainel());
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel montarPainel() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(new java.awt.Color(240, 248, 255));
        painel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Cadastro de Paciente - TFD+");
        titulo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.insets = new Insets(0, 0, 20, 0);
        painel.add(titulo, c);

        adicionarCampo(painel, 1, "Nome:", txtNome);
        adicionarCampo(painel, 2, "CPF:", txtCpf);
        adicionarCampo(painel, 3, "CNS:", txtCns);
        adicionarCampo(painel, 4, "Telefone:", txtTelefone);
        adicionarCampo(painel, 5, "Cidade:", txtCidade);

        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnLista = new JButton("Ver pacientes");
        btnSalvar.addActionListener(e -> salvar());
        btnLimpar.addActionListener(e -> limpar());
        btnLista.addActionListener(e -> new TelaListarPacientes(controller).setVisible(true));

        JPanel botoes = new JPanel();
        botoes.setOpaque(false);
        botoes.add(btnSalvar);
        botoes.add(btnLimpar);
        botoes.add(btnLista);
        c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 6; c.gridwidth = 2; c.insets = new Insets(20, 0, 0, 0);
        painel.add(botoes, c);
        return painel;
    }

    private void adicionarCampo(JPanel painel, int linha, String rotulo, JTextField campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = linha; c.insets = new Insets(5, 0, 5, 10); c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        painel.add(new JLabel(rotulo), c);
        c.gridx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        painel.add(campo, c);
    }

    private void salvar() {
        ResultadoOperacao resultado = controller.cadastrar(
                txtNome.getText(), txtCpf.getText(), txtCns.getText(),
                txtTelefone.getText(), txtCidade.getText());
        if (resultado.sucesso()) {
            JOptionPane.showMessageDialog(this, resultado.mensagem());
            limpar();
        } else {
            JOptionPane.showMessageDialog(this, resultado.mensagem(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpar() {
        txtNome.setText("");
        txtCpf.setText("");
        txtCns.setText("");
        txtTelefone.setText("");
        txtCidade.setText("");
        txtNome.requestFocusInWindow();
    }
}
