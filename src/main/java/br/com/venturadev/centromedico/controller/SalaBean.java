/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.enuns.StatusConsulta;
import br.com.venturadev.centromedico.enuns.TipoSala;
import br.com.venturadev.centromedico.model.Sala;
import br.com.venturadev.centromedico.service.SalaService;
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
public class SalaBean implements Serializable {

    @Inject
    private SalaService salaService;

    private Sala sala = new Sala();
    private List<Sala> salas;

    @PostConstruct
    public void init() {
        listar();
    }

    public void novo() {
        this.sala = new Sala();
    }

    public void salvar() {
        try {
            salaService.salvar(sala);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Sala salva com sucesso!"));
            listar();
            novo();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao salvar sala."));
        }
    }

    public void prepararEdicao(Sala s) {
        this.sala = s;
    }

    public void listar() {
        salas = salaService.listarTodas();
    }

    // Getters e Setters
    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public List<Sala> getSalas() {
        return salas;
    }
    
     public TipoSala[] getStatusList() {
        return TipoSala.values();
    }
}
