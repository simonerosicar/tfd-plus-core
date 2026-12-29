package com.tfd.plus.desktop;

import com.tfd.plus.repositorio.jdbc.ConfiguracaoBanco;
import com.tfd.plus.repositorio.jdbc.FabricaConexao;
import com.tfd.plus.repositorio.jdbc.PacienteRepositorioJdbc;
import com.tfd.plus.servico.AuditoriaConsole;
import com.tfd.plus.servico.PacienteService;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Ponto de entrada da versão desktop (com MySQL). É a "raiz de composição": o único lugar que
 * sabe qual implementação concreta usar e liga as peças (injeção de dependência manual).
 */
public class AppDesktop {

    public static void main(String[] args) {
        try {
            ConfiguracaoBanco configuracao = ConfiguracaoBanco.carregar();
            PacienteService servico = new PacienteService(
                    new PacienteRepositorioJdbc(new FabricaConexao(configuracao)), new AuditoriaConsole());
            PacienteController controller = new PacienteController(servico);
            SwingUtilities.invokeLater(() -> new TelaCadastroPaciente(controller).setVisible(true));
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Configuração", JOptionPane.ERROR_MESSAGE);
        }
    }
}
