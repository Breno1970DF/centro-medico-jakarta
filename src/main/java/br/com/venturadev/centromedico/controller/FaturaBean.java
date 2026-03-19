/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Fatura;
import br.com.venturadev.centromedico.service.FaturaService;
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
public class FaturaBean implements Serializable {

    @Inject
    private FaturaService faturaService;

    private final Fatura fatura = new Fatura();
    private List<Fatura> faturas;

    @PostConstruct
    public void init() {
        listar();
    }

    public void listar() {
        faturas = faturaService.listarTodas();
    }

    public void registrarPagamento(Fatura f) {
        try {
            faturaService.baixarFatura(f);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Pagamento Confirmado!"));
            listar();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao processar", e.getMessage()));
        }
    }

    // Getters e Setters
    public Fatura getFatura() {
        return fatura;
    }

    public FaturaService getFaturaService() {
        return faturaService;
    }

    public void setFaturaService(FaturaService faturaService) {
        this.faturaService = faturaService;
    }

    public List<Fatura> getFaturas() {
        return faturas;
    }
}
