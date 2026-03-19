/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Recepcionista;
import br.com.venturadev.centromedico.service.RecepcionistaService;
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
public class RecepcionistaBean implements Serializable {

    @Inject
    private RecepcionistaService recepcionistaService;

    private Recepcionista recepcionista = new Recepcionista();
    private List<Recepcionista> lista;

    @PostConstruct
    public void init() {
        atualizarLista();
    }

    public void novo() {
        this.recepcionista = new Recepcionista();
    }

    public void salvar() {
        try {
            recepcionistaService.salvar(recepcionista);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Sucesso", "Recepcionista cadastrada!"));
            atualizarLista();
            novo();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Erro ao salvar."));
        }
    }

    public void prepararEdicao(Recepcionista r) {
        this.recepcionista = r;
    }

    private void atualizarLista() {
        lista = recepcionistaService.listarTodas();
    }

    // Getters e Setters
    public Recepcionista getRecepcionista() {
        return recepcionista;
    }

    public List<Recepcionista> getLista() {
        return lista;
    }

    public RecepcionistaService getRecepcionistaService() {
        return recepcionistaService;
    }

    public void setRecepcionistaService(RecepcionistaService recepcionistaService) {
        this.recepcionistaService = recepcionistaService;
    }
    
}
