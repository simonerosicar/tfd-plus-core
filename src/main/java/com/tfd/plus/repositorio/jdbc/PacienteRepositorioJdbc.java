package com.tfd.plus.repositorio.jdbc;

import com.tfd.plus.excecao.RepositorioException;
import com.tfd.plus.modelo.NecessidadeEspecial;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.repositorio.PacienteRepositorio;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementação JDBC (MySQL) do repositório de pacientes. Usa a mesma tabela "paciente"
 * que o Hibernate gerava no projeto anterior (colunas em snake_case).
 */
public class PacienteRepositorioJdbc implements PacienteRepositorio {

    private static final String COLUNAS = "id, nome, cpf, cns, data_nascimento, nome_mae, nacionalidade, "
            + "telefone, nome_contato_recado, telefone_recado, endereco, numero, bairro, cidade, "
            + "ponto_referencia, observacoes, necessidade_especial, ativo";
    private static final String SELECT = "SELECT " + COLUNAS + " FROM paciente";

    private final FabricaConexao fabrica;

    public PacienteRepositorioJdbc(FabricaConexao fabrica) {
        this.fabrica = fabrica;
    }

    @Override
    public Paciente salvar(Paciente paciente) {
        return paciente.getId() == null ? inserir(paciente) : atualizar(paciente);
    }

    private Paciente inserir(Paciente p) {
        String sql = "INSERT INTO paciente (nome, cpf, cns, data_nascimento, nome_mae, nacionalidade, telefone, "
                + "nome_contato_recado, telefone_recado, endereco, numero, bairro, cidade, ponto_referencia, "
                + "observacoes, necessidade_especial, ativo) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conexao = fabrica.abrir();
             PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(stmt, p);
            stmt.executeUpdate();
            try (ResultSet chaves = stmt.getGeneratedKeys()) {
                if (chaves.next()) {
                    p.setId(chaves.getLong(1));
                }
            }
            return p;
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao salvar paciente.", e);
        }
    }

    private Paciente atualizar(Paciente p) {
        String sql = "UPDATE paciente SET nome=?, cpf=?, cns=?, data_nascimento=?, nome_mae=?, nacionalidade=?, "
                + "telefone=?, nome_contato_recado=?, telefone_recado=?, endereco=?, numero=?, bairro=?, "
                + "cidade=?, ponto_referencia=?, observacoes=?, necessidade_especial=?, ativo=? WHERE id=?";
        try (Connection conexao = fabrica.abrir();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            preencher(stmt, p);
            stmt.setLong(18, p.getId());
            stmt.executeUpdate();
            return p;
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao atualizar paciente.", e);
        }
    }

    @Override
    public Optional<Paciente> buscarPorId(Long id) {
        return buscarUm(SELECT + " WHERE id = ?", id);
    }

    @Override
    public Optional<Paciente> buscarPorCns(String cns) {
        return buscarUm(SELECT + " WHERE cns = ?", cns);
    }

    @Override
    public List<Paciente> buscarPorNomeIgnorandoCaixa(String nome) {
        return buscarVarios(SELECT + " WHERE LOWER(nome) = LOWER(?)", nome);
    }

    @Override
    public boolean existePorNomeETelefone(String nome, String telefone) {
        String sql = "SELECT COUNT(*) FROM paciente WHERE nome <=> ? AND telefone <=> ?";
        try (Connection conexao = fabrica.abrir();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, telefone);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getLong(1) > 0;
            }
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao consultar duplicidade de paciente.", e);
        }
    }

    @Override
    public List<Paciente> listarTodos() {
        return buscarVarios(SELECT + " ORDER BY nome");
    }

    // ---- utilitários ----

    private Optional<Paciente> buscarUm(String sql, Object parametro) {
        List<Paciente> resultado = buscarVarios(sql, parametro);
        return resultado.isEmpty() ? Optional.empty() : Optional.of(resultado.get(0));
    }

    private List<Paciente> buscarVarios(String sql, Object... parametros) {
        try (Connection conexao = fabrica.abrir();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            for (int i = 0; i < parametros.length; i++) {
                stmt.setObject(i + 1, parametros[i]);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                List<Paciente> lista = new ArrayList<>();
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
                return lista;
            }
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao consultar pacientes.", e);
        }
    }

    private void preencher(PreparedStatement stmt, Paciente p) throws SQLException {
        stmt.setString(1, p.getNome());
        stmt.setString(2, p.getCpf());
        stmt.setString(3, p.getCns());
        if (p.getDataNascimento() == null) {
            stmt.setNull(4, Types.DATE);
        } else {
            stmt.setDate(4, Date.valueOf(p.getDataNascimento()));
        }
        stmt.setString(5, p.getNomeMae());
        stmt.setString(6, p.getNacionalidade());
        stmt.setString(7, p.getTelefone());
        stmt.setString(8, p.getNomeContatoRecado());
        stmt.setString(9, p.getTelefoneRecado());
        stmt.setString(10, p.getEndereco());
        stmt.setString(11, p.getNumero());
        stmt.setString(12, p.getBairro());
        stmt.setString(13, p.getCidade());
        stmt.setString(14, p.getPontoReferencia());
        stmt.setString(15, p.getObservacoes());
        stmt.setString(16, p.getNecessidadeEspecial() == null ? null : p.getNecessidadeEspecial().name());
        stmt.setBoolean(17, p.isAtivo());
    }

    private Paciente mapear(ResultSet rs) throws SQLException {
        Paciente p = new Paciente();
        p.setId(rs.getLong("id"));
        p.setNome(rs.getString("nome"));
        p.setCpf(rs.getString("cpf"));
        p.setCns(rs.getString("cns"));
        Date nascimento = rs.getDate("data_nascimento");
        p.setDataNascimento(nascimento == null ? null : nascimento.toLocalDate());
        p.setNomeMae(rs.getString("nome_mae"));
        p.setNacionalidade(rs.getString("nacionalidade"));
        p.setTelefone(rs.getString("telefone"));
        p.setNomeContatoRecado(rs.getString("nome_contato_recado"));
        p.setTelefoneRecado(rs.getString("telefone_recado"));
        p.setEndereco(rs.getString("endereco"));
        p.setNumero(rs.getString("numero"));
        p.setBairro(rs.getString("bairro"));
        p.setCidade(rs.getString("cidade"));
        p.setPontoReferencia(rs.getString("ponto_referencia"));
        p.setObservacoes(rs.getString("observacoes"));
        String necessidade = rs.getString("necessidade_especial");
        p.setNecessidadeEspecial(necessidade == null ? NecessidadeEspecial.NENHUMA
                : NecessidadeEspecial.valueOf(necessidade));
        p.setAtivo(rs.getBoolean("ativo"));
        return p;
    }
}
