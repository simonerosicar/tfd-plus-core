package com.tfd.plus.modelo;

import java.time.LocalDateTime;

/**
 * Registro de abastecimento de um veículo.
 */
public class Abastecimento {

    private Long id;
    private LocalDateTime dataHora = LocalDateTime.now();
    private Double kmNoAbastecimento;
    private Double litros;
    private Double valorTotal;
    private String posto;
    private Veiculo veiculo;
    private Motorista motorista;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public Double getKmNoAbastecimento() { return kmNoAbastecimento; }
    public void setKmNoAbastecimento(Double kmNoAbastecimento) { this.kmNoAbastecimento = kmNoAbastecimento; }

    public Double getLitros() { return litros; }
    public void setLitros(Double litros) { this.litros = litros; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public String getPosto() { return posto; }
    public void setPosto(String posto) { this.posto = posto; }

    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }

    public Motorista getMotorista() { return motorista; }
    public void setMotorista(Motorista motorista) { this.motorista = motorista; }

}
