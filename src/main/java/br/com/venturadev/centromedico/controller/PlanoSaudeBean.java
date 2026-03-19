/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Convenio;
import br.com.venturadev.centromedico.model.PlanoSaude;
import br.com.venturadev.centromedico.service.ConvenioService;
import br.com.venturadev.centromedico.service.PlanoSaudeService;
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
public class PlanoSaudeBean implements Serializable {

    @Inject
    private PlanoSaudeService planoSaudeService;
    @Inject
    private ConvenioService convenioService;

    private PlanoSaude plano = new PlanoSaude();
    private List<PlanoSaude> planos;
    private List<Convenio> convenios;

    @PostConstruct
    public void init() {
        planos = planoSaudeService.buscarTodos();
        convenios = convenioService.buscarTodos();
    }

    public void novo() {
        this.plano = new PlanoSaude();
    }

    public void salvar() {
        planoSaudeService.salvar(plano);
        planos = planoSaudeService.buscarTodos();
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Plano Salvo com Sucesso"));
    }

    // Getters e Setters
    public PlanoSaude getPlano() {
        return plano;
    }

    public void setPlano(PlanoSaude plano) {
        this.plano = plano;
    }

    public List<PlanoSaude> getPlanos() {
        return planos;
    }

    public List<Convenio> getConvenios() {
        return convenios;
    }
}
