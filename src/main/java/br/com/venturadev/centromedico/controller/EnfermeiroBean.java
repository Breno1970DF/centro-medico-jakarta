/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Enfermeiro;
import br.com.venturadev.centromedico.service.EnfermeiroService;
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
public class EnfermeiroBean implements Serializable {

    @Inject
    private EnfermeiroService enfermeiroService;

    private Enfermeiro enfermeiro = new Enfermeiro();
    private List<Enfermeiro> enfermeiros;

    @PostConstruct
    public void init() {
        listar();
    }

    public void listar() {
        enfermeiros = enfermeiroService.listarTodos();
    }

    public void novo() {
        this.enfermeiro = new Enfermeiro();
    }

    public void salvar() {
        try {
            enfermeiroService.salvar(enfermeiro);
            novo();
            listar();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Sucesso", "Enfermeiro cadastrado com sucesso!"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Erro ao salvar enfermeiro."));
        }
    }

    // Getters e Setters
    public Enfermeiro getEnfermeiro() {
        return enfermeiro;
    }

    public void setEnfermeiro(Enfermeiro enfermeiro) {
        this.enfermeiro = enfermeiro;
    }

    public List<Enfermeiro> getEnfermeiros() {
        return enfermeiros;
    }

    public EnfermeiroService getEnfermeiroService() {
        return enfermeiroService;
    }

    public void setEnfermeiroService(EnfermeiroService enfermeiroService) {
        this.enfermeiroService = enfermeiroService;
    }
    
    
}
