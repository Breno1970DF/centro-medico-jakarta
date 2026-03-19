/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.ClinicaMedica;
import br.com.venturadev.centromedico.service.ClinicaMedicaService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class ClinicaMedicaBean implements Serializable {

    @Inject
    private ClinicaMedicaService service;

    private ClinicaMedica clinicaMedica = new ClinicaMedica();
    private List<ClinicaMedica> listaAtendimentos;

    @PostConstruct
    public void init() {
        listaAtendimentos = service.listarResumoAtendimentos();
        if (listaAtendimentos == null) {
            listaAtendimentos = new java.util.ArrayList<>();
        }
    }

    public void carregarAtendimentos() {
        listaAtendimentos = service.listarResumoAtendimentos();
    }

    public void finalizarAtendimento() {
        try {
            service.registrarAtendimentoCompleto(clinicaMedica);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Atendimento Registrado no Prontuário!"));
            clinicaMedica = new ClinicaMedica();
            carregarAtendimentos();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage()));
        }
    }

    // Getters e Setters
    public ClinicaMedica getClinicaMedica() {
        return clinicaMedica;
    }

    public void setClinicaMedica(ClinicaMedica clinicaMedica) {
        this.clinicaMedica = clinicaMedica;
    }

    public List<ClinicaMedica> getListaAtendimentos() {
        return listaAtendimentos;
    }
}
