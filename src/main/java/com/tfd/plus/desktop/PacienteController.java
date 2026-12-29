package com.tfd.plus.desktop;

import com.tfd.plus.excecao.RegraNegocioException;
import com.tfd.plus.excecao.RepositorioException;
import com.tfd.plus.modelo.Paciente;
import com.tfd.plus.servico.PacienteService;
import java.util.List;

/**
 * Ponte entre as telas Swing e o serviço. Converte o que o usuário digitou em um Paciente
 * e traduz exceções em mensagens. As telas não contêm regra de negócio nem acesso a dados.
 */
public class PacienteController {

    private final PacienteService servico;

    public PacienteController(PacienteService servico) {
        this.servico = servico;
    }

    public ResultadoOperacao cadastrar(String nome, String cpf, String cns, String telefone, String cidade) {
        Paciente paciente = new Paciente();
        paciente.setNome(textoOuNulo(nome));
        paciente.setCpf(textoOuNulo(cpf));
        paciente.setCns(textoOuNulo(cns));
        paciente.setTelefone(textoOuNulo(telefone));
        paciente.setCidade(textoOuNulo(cidade));
        try {
            servico.salvarPaciente(paciente);
            return new ResultadoOperacao(true, "Paciente salvo com sucesso!");
        } catch (RegraNegocioException e) {
            return new ResultadoOperacao(false, e.getMessage());
        } catch (RepositorioException e) {
            return new ResultadoOperacao(false, "Erro de banco de dados: " + e.getMessage());
        }
    }

    /** Pode lançar {@link RepositorioException}; a tela decide como avisar o usuário. */
    public List<Paciente> listar() {
        return servico.listarTodos();
    }

    /** Campo vazio vira null (senão dois pacientes sem CNS pareceriam "CNS duplicado"). */
    private String textoOuNulo(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return texto.trim();
    }
}
