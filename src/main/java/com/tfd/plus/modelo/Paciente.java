package com.tfd.plus.modelo;

import java.time.LocalDate;

/**
 * Paciente atendido pelo programa TFD (entidade de domínio, sem dependência de Swing, JPA ou Spring).
 */
public class Paciente {

    private Long id;
    private String nome;
    private String cpf;
    private String cns;
    private LocalDate dataNascimento;
    private String nomeMae;
    private String nacionalidade;
    private String telefone;
    private String nomeContatoRecado;
    private String telefoneRecado;
    private String endereco;
    private String numero;
    private String bairro;
    private String cidade;
    private String pontoReferencia;
    private String observacoes;
    private NecessidadeEspecial necessidadeEspecial = NecessidadeEspecial.NENHUMA;
    private boolean ativo = true;

    public Paciente() { }

    /** Construtor de cópia: usado para guardar o estado anterior na auditoria. */
    public Paciente(Paciente o) {
        this.id = o.id;
        this.nome = o.nome;
        this.cpf = o.cpf;
        this.cns = o.cns;
        this.dataNascimento = o.dataNascimento;
        this.nomeMae = o.nomeMae;
        this.nacionalidade = o.nacionalidade;
        this.telefone = o.telefone;
        this.nomeContatoRecado = o.nomeContatoRecado;
        this.telefoneRecado = o.telefoneRecado;
        this.endereco = o.endereco;
        this.numero = o.numero;
        this.bairro = o.bairro;
        this.cidade = o.cidade;
        this.pontoReferencia = o.pontoReferencia;
        this.observacoes = o.observacoes;
        this.necessidadeEspecial = o.necessidadeEspecial;
        this.ativo = o.ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getCns() { return cns; }
    public void setCns(String cns) { this.cns = cns; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getNomeMae() { return nomeMae; }
    public void setNomeMae(String nomeMae) { this.nomeMae = nomeMae; }

    public String getNacionalidade() { return nacionalidade; }
    public void setNacionalidade(String nacionalidade) { this.nacionalidade = nacionalidade; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getNomeContatoRecado() { return nomeContatoRecado; }
    public void setNomeContatoRecado(String nomeContatoRecado) { this.nomeContatoRecado = nomeContatoRecado; }

    public String getTelefoneRecado() { return telefoneRecado; }
    public void setTelefoneRecado(String telefoneRecado) { this.telefoneRecado = telefoneRecado; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getPontoReferencia() { return pontoReferencia; }
    public void setPontoReferencia(String pontoReferencia) { this.pontoReferencia = pontoReferencia; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public NecessidadeEspecial getNecessidadeEspecial() { return necessidadeEspecial; }
    public void setNecessidadeEspecial(NecessidadeEspecial necessidadeEspecial) { this.necessidadeEspecial = necessidadeEspecial; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

}
