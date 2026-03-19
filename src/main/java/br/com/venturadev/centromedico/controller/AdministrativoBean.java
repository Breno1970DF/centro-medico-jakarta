/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Administrativo;
import br.com.venturadev.centromedico.service.AdministrativoService;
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
public class AdministrativoBean implements Serializable {

    @Inject
    private AdministrativoService administrativoService;

    private Administrativo administrativo = new Administrativo();
    private List<Administrativo> lista = new ArrayList<>();

    @PostConstruct
    public void init() {
        listar();
    }

    public void novo() {
        this.administrativo = new Administrativo();
    }

    public void salvar() {
        try {
            administrativoService.salvar(administrativo);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Sucesso", "Colaborador salvo!"));
            listar();
            novo();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao salvar."));
        }
    }

    public void listar() {
        lista = administrativoService.listarTodos();
    }

    public void prepararEdicao(Administrativo adm) {
        this.administrativo = adm;
    }

    // Getters e Setters
    public Administrativo getAdministrativo() {
        return administrativo;
    }

    public void setAdministrativo(Administrativo administrativo) {
        this.administrativo = administrativo;
    }

    public List<Administrativo> getLista() {
        return lista;
    }
}
