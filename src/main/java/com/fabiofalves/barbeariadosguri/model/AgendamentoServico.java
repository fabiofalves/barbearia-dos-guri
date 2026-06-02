package com.fabiofalves.barbeariadosguri.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "agendamento_servico")
public class AgendamentoServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_agendamento_servico")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_agendamento", referencedColumnName = "id_agendamento")
    @JsonIgnore
    private Agendamento agendamento;

    @ManyToOne
    @JoinColumn(name = "id_servico", referencedColumnName = "id_servico")
    private Servico servico;

    @Column(name = "preco_total")
    private BigDecimal precoTotal;

    @Column(name = "duracao_total")
    private Integer duracaoTotal;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public BigDecimal getPrecoTotal() {
        return precoTotal;
    }

    public void setPrecoTotal(BigDecimal precoTotal) {
        this.precoTotal = precoTotal;
    }

    public Integer getDuracaoTotal() {
        return duracaoTotal;
    }

    public void setDuracaoTotal(Integer duracaoTotal) {
        this.duracaoTotal = duracaoTotal;
    }


    /**
     * Calcula automaticamente os valores antes de persistir no banco
     */
    @PrePersist
    @PreUpdate
    public void calcularValoresBancoAntesDeVoltar() {
        this.calcularValoresTotal();
    }

    /**
     * Calcula o preço total com base no serviço associado
     */
    public void calcularPrecoTotal() {
        if (this.servico != null && this.servico.getPreco() != null) {
            this.precoTotal = this.servico.getPreco();
        }
    }

    /**
     * Calcula a duração total com base no serviço associado
     */
    public void calcularDuracaoTotal() {
        if (this.servico != null && this.servico.getDuracao() != null) {
            this.duracaoTotal = this.servico.getDuracao();
        }
    }

    /**
     * Calcula tanto o preço quanto a duração
     */
    public void calcularValoresTotal() {
        calcularPrecoTotal();
        calcularDuracaoTotal();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AgendamentoServico that = (AgendamentoServico) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
