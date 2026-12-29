package com.tfd.plus.modelo;

import java.time.LocalDateTime;

/**
 * Agendamento de exame/consulta de um paciente.
 */
public class Agendamento {

    private Long id;
    private String chaveConfirmacao;
    private String codigoSolicitacao;
    private String procedimento;
    private String unidadeExecutante;
    private LocalDateTime dataHoraExame;
    private String nomeAcompanhante;
    private String cpfAcompanhante;
    private Paciente paciente;
    private Viagem viagem;
    private StatusAgendamento status = StatusAgendamento.PENDENTE;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getChaveConfirmacao() { return chaveConfirmacao; }
    public void setChaveConfirmacao(String chaveConfirmacao) { this.chaveConfirmacao = chaveConfirmacao; }

    public String getCodigoSolicitacao() { return codigoSolicitacao; }
    public void setCodigoSolicitacao(String codigoSolicitacao) { this.codigoSolicitacao = codigoSolicitacao; }

    public String getProcedimento() { return procedimento; }
    public void setProcedimento(String procedimento) { this.procedimento = procedimento; }

    public String getUnidadeExecutante() { return unidadeExecutante; }
    public void setUnidadeExecutante(String unidadeExecutante) { this.unidadeExecutante = unidadeExecutante; }

    public LocalDateTime getDataHoraExame() { return dataHoraExame; }
    public void setDataHoraExame(LocalDateTime dataHoraExame) { this.dataHoraExame = dataHoraExame; }

    public String getNomeAcompanhante() { return nomeAcompanhante; }
    public void setNomeAcompanhante(String nomeAcompanhante) { this.nomeAcompanhante = nomeAcompanhante; }

    public String getCpfAcompanhante() { return cpfAcompanhante; }
    public void setCpfAcompanhante(String cpfAcompanhante) { this.cpfAcompanhante = cpfAcompanhante; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public Viagem getViagem() { return viagem; }
    public void setViagem(Viagem viagem) { this.viagem = viagem; }

    public StatusAgendamento getStatus() { return status; }
    public void setStatus(StatusAgendamento status) { this.status = status; }

}
