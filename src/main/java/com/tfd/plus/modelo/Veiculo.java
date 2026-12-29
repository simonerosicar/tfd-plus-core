package com.tfd.plus.modelo;

import java.time.LocalDate;

/**
 * Veículo da frota (van, ambulância).
 */
public class Veiculo {

    private Long id;
    private String modelo;
    private String placa;
    private String renavam;
    private int capacidade;
    private double kmAtual;
    private LocalDate proximaRevisao;
    private boolean emManutencao = false;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getRenavam() { return renavam; }
    public void setRenavam(String renavam) { this.renavam = renavam; }

    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public double getKmAtual() { return kmAtual; }
    public void setKmAtual(double kmAtual) { this.kmAtual = kmAtual; }

    public LocalDate getProximaRevisao() { return proximaRevisao; }
    public void setProximaRevisao(LocalDate proximaRevisao) { this.proximaRevisao = proximaRevisao; }

    public boolean isEmManutencao() { return emManutencao; }
    public void setEmManutencao(boolean emManutencao) { this.emManutencao = emManutencao; }

}
