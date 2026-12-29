package com.tfd.plus.modelo;

import java.time.LocalDateTime;

/**
 * Viagem que transporta pacientes agendados.
 */
public class Viagem {

    private Long id;
    private String destino;
    private LocalDateTime dataSaida;
    private Motorista motorista;
    private Veiculo veiculo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public LocalDateTime getDataSaida() { return dataSaida; }
    public void setDataSaida(LocalDateTime dataSaida) { this.dataSaida = dataSaida; }

    public Motorista getMotorista() { return motorista; }
    public void setMotorista(Motorista motorista) { this.motorista = motorista; }

    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }

}
