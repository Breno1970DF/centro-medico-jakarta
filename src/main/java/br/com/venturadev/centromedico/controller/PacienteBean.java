/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Paciente;
import br.com.venturadev.centromedico.service.PacienteService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class PacienteBean implements Serializable {

    @Inject
    private PacienteService pacienteService;

    private Paciente paciente = new Paciente();
    private List<Paciente> pacientes;

    @PostConstruct
    public void init() {
        pacientes = pacienteService.buscarTodos();
    }

    public void salvar() {
        try {
            pacienteService.registrarPaciente(paciente);
            paciente = new Paciente();
            pacientes = pacienteService.buscarTodos();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Sucesso", "Paciente salvo com êxito!"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage()));
        }
    }

    // Getters e Setters
    public Paciente getPaciente() {
        return paciente;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }
}
