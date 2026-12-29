package com.tfd.plus.repositorio.jdbc;

import com.tfd.plus.excecao.RepositorioException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Único lugar do sistema que abre conexões (antes, o código de conexão era copiado em cada tela/DAO). */
public class FabricaConexao {

    private final ConfiguracaoBanco configuracao;

    public FabricaConexao(ConfiguracaoBanco configuracao) {
        this.configuracao = configuracao;
    }

    public Connection abrir() {
        try {
            return DriverManager.getConnection(configuracao.url(), configuracao.usuario(), configuracao.senha());
        } catch (SQLException e) {
            throw new RepositorioException("Não foi possível conectar ao banco de dados.", e);
        }
    }
}
