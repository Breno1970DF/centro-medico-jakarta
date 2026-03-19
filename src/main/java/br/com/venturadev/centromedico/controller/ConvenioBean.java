/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Convenio;
import br.com.venturadev.centromedico.service.ConvenioService;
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
public class ConvenioBean implements Serializable {

    @Inject
    private ConvenioService convenioService;

    private Convenio convenio = new Convenio();
    private List<Convenio> convenios;

    @PostConstruct
    public void init() {
        listar();
    }

    public void listar() {
        convenios = convenioService.buscarTodos();
    }

    public void novo() {
        this.convenio = new Convenio();
    }

    public void salvar() {
        try {

            convenioService.salvar(convenio);
            novo();
            listar();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Sucesso", "Convênio registrado com sucesso!"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Erro ao salvar convênio."));
        }
    }

    // Getters e Setters
    public Convenio getConvenio() {
        return convenio;
    }

    public void setConvenio(Convenio convenio) {
        this.convenio = convenio;
    }

    public List<Convenio> getConvenios() {
        return convenios;
    }

    public ConvenioService getConvenioService() {
        return convenioService;
    }

    public void setConvenioService(ConvenioService convenioService) {
        this.convenioService = convenioService;
    }
    
    
}
