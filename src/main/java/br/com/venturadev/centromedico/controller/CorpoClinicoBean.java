/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.CorpoClinico;
import br.com.venturadev.centromedico.service.CorpoClinicoService;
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
public class CorpoClinicoBean implements Serializable {

    @Inject
    private CorpoClinicoService corpoClinicoService;

    private List<CorpoClinico> profissionais;
    private CorpoClinico selecionado;
    private String novaEspecialidade;

    @PostConstruct
    public void init() {
        profissionais = corpoClinicoService.listarTodos();
    }

    public void adicionarEspecialidade() {
        if (novaEspecialidade != null && !novaEspecialidade.trim().isEmpty()) {
            selecionado.getEspecialidades().add(novaEspecialidade.trim());
            novaEspecialidade = "";
        }
    }

    public void removerEspecialidade(String esp) {
        selecionado.getEspecialidades().remove(esp);
    }

    public void salvar() {
        try {
            corpoClinicoService.salvar(selecionado);
            init();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Sucesso", "Perfil clínico atualizado!"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Erro ao salvar."));
        }
    }

    // Getters e Setters
    public List<CorpoClinico> getProfissionais() {
        return profissionais;
    }

    public CorpoClinico getSelecionado() {
        return selecionado;
    }

    public void setSelecionado(CorpoClinico selecionado) {
        this.selecionado = selecionado;
    }

    public String getNovaEspecialidade() {
        return novaEspecialidade;
    }

    public void setNovaEspecialidade(String novaEspecialidade) {
        this.novaEspecialidade = novaEspecialidade;
    }

    public CorpoClinicoService getCorpoClinicoService() {
        return corpoClinicoService;
    }

    public void setCorpoClinicoService(CorpoClinicoService corpoClinicoService) {
        this.corpoClinicoService = corpoClinicoService;
    }
    
}
