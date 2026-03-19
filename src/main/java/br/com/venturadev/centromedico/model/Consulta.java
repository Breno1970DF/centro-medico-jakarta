/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import br.com.venturadev.centromedico.enuns.StatusConsulta;
import br.com.venturadev.centromedico.model.PlanoSaude;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultas")
public class Consulta implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusConsulta status;

    @Column(name = "motivo_principal", columnDefinition = "TEXT")
    private String motivoPrincipal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medico", nullable = false)
    private Medico medico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sala")
    private Sala sala;

    public Consulta() {
        this.status = StatusConsulta.AGENDADA;
    }

    // --- Métodos de Negócio (Máquina de Estados) ---
    public void iniciar() {
        if (this.status == StatusConsulta.AGENDADA) {
            this.status = StatusConsulta.EM_ANDAMENTO;
        } else {
            throw new IllegalStateException("A consulta só pode ser iniciada se estiver AGENDADA.");
        }
    }

    public void finalizar() {
        if (this.status == StatusConsulta.EM_ANDAMENTO) {
            this.status = StatusConsulta.REALIZADA;
        } else {
            throw new IllegalStateException("A consulta só pode ser finalizada se estiver EM ANDAMENTO.");
        }
    }

    public void cancelar(String motivo) {
        this.status = StatusConsulta.CANCELADA;
        this.motivoPrincipal += "\n[CANCELAMENTO]: " + motivo;
    }
    
    public PlanoSaude getPlanoDeSaude() {
        if (this.paciente != null) {
            return this.paciente.getPlanoSaude();
        }
        return null;
    }


    // --- Getters e Setters ---
    // (Omitidos para brevidade, mas essenciais para o JPA)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusConsulta getStatus() {
        return status;
    }

    public void setStatus(StatusConsulta status) {
        this.status = status;
    }

    public String getMotivoPrincipal() {
        return motivoPrincipal;
    }

    public void setMotivoPrincipal(String motivoPrincipal) {
        this.motivoPrincipal = motivoPrincipal;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
    
    
}
