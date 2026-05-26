package com.fabiofalves.barbeariadosguri.model;

import com.fabiofalves.barbeariadosguri.model.enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "agendamento")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_agendamento")
    private Long id;

    @Column(name = "data_hora_agendamento")
    private LocalDateTime dataHoraAgendamento;

    @Column (name = "registro_data_hora")
    private LocalDateTime registroDataHora;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_profissional", referencedColumnName = "id_profissional")
    private Profissional profissional;

    @OneToMany(mappedBy = "agendamento", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<AgendamentoServico> servicos;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHoraAgendamento() {
        return dataHoraAgendamento;
    }

    public void setDataHoraAgendamento(LocalDateTime dataHoraAgendamento) {
        this.dataHoraAgendamento = dataHoraAgendamento;
    }

    public LocalDateTime getRegistroDataHora() {
        return registroDataHora;
    }

    public void setRegistroDataHora(LocalDateTime registroDataHora) {
        this.registroDataHora = registroDataHora;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public List<AgendamentoServico> getServicos() {
        return servicos;
    }

    public void setServicos(List<AgendamentoServico> servicos) {
        this.servicos = servicos;
    }

    // Método auxiliar útil para adicionar serviços
    public void adicionarServico(AgendamentoServico agendamentoServico) {
        this.servicos.add(agendamentoServico);
        agendamentoServico.setAgendamento(this);
    }

    // Método auxiliar para remover serviços
    public void removerServico(AgendamentoServico agendamentoServico) {
        this.servicos.remove(agendamentoServico);
        agendamentoServico.setAgendamento(null);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Agendamento that = (Agendamento) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
