/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "clinica_medica")
public class ClinicaMedica implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Vínculo com a Triagem (Registro Clínico)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "triagem_id")
    private Triagem triagem;

    // Vínculo com o Enfermeiro que realizou a triagem
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enfermeiro_id")
    private Enfermeiro enfermeiro; // Assumindo que você usa uma classe Profissional ou Enfermeiro

    // Vínculo com o Médico da consulta
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id")
    private Medico medico;

    // Vínculo com o Paciente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    // Vínculo com o Tipo de Exame (se houver pedido)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_exame_id")
    private TipoExame tipoExame;

    // Vínculo com o Registro Geral/Prontuário
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registro_id")
    private PedidoExame registro;

    public ClinicaMedica() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Triagem getTriagem() {
        return triagem;
    }

    public void setTriagem(Triagem triagem) {
        this.triagem = triagem;
    }

    public Enfermeiro getEnfermeiro() {
        return enfermeiro;
    }

    public void setEnfermeiro(Enfermeiro enfermeiro) {
        this.enfermeiro = enfermeiro;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public TipoExame getTipoExame() {
        return tipoExame;
    }

    public void setTipoExame(TipoExame tipoExame) {
        this.tipoExame = tipoExame;
    }

    public PedidoExame getExame() {
        return registro;
    }

    public void setPedidoExame(PedidoExame registro) {
        this.registro = registro;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ClinicaMedica that = (ClinicaMedica) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public PedidoExame getRegistro() {
        return registro;
    }

    public void setRegistro(PedidoExame registro) {
        this.registro = registro;
    }

}
