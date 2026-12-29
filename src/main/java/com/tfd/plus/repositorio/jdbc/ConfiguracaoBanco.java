package com.tfd.plus.repositorio.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Dados de conexão lidos de FORA do código: variáveis de ambiente (TFD_DB_URL, TFD_DB_USER,
 * TFD_DB_PASSWORD) ou arquivo tfd.properties. Usuário e senha nunca ficam no código-fonte.
 */
public record ConfiguracaoBanco(String url, String usuario, String senha) {

    private static final String URL_PADRAO = "jdbc:mysql://localhost:3306/tfd_aviso_mais";
    private static final String ARQUIVO_PADRAO = "tfd.properties";

    public static ConfiguracaoBanco carregar() {
        Properties arquivo = lerArquivo();
        String url = valor("TFD_DB_URL", "db.url", arquivo, URL_PADRAO);
        String usuario = valor("TFD_DB_USER", "db.user", arquivo, null);
        String senha = valor("TFD_DB_PASSWORD", "db.password", arquivo, null);
        if (usuario == null || senha == null) {
            throw new IllegalStateException("Configure o banco: defina TFD_DB_USER e TFD_DB_PASSWORD "
                    + "(variáveis de ambiente) ou crie o arquivo tfd.properties a partir de "
                    + "tfd.properties.example.");
        }
        return new ConfiguracaoBanco(url, usuario, senha);
    }

    private static String valor(String variavel, String chave, Properties arquivo, String padrao) {
        String doAmbiente = System.getenv(variavel);
        if (doAmbiente != null && !doAmbiente.isBlank()) {
            return doAmbiente;
        }
        return arquivo.getProperty(chave, padrao);
    }

    private static Properties lerArquivo() {
        Properties propriedades = new Properties();
        Path caminho = Path.of(System.getenv().getOrDefault("TFD_CONFIG", ARQUIVO_PADRAO));
        if (Files.exists(caminho)) {
            try (InputStream entrada = Files.newInputStream(caminho)) {
                propriedades.load(entrada);
            } catch (IOException e) {
                throw new IllegalStateException("Não foi possível ler " + caminho, e);
            }
        }
        return propriedades;
    }
}
