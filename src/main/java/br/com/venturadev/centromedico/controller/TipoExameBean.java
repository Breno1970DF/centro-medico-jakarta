/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.TipoExame;
import br.com.venturadev.centromedico.service.TipoExameService;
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
public class TipoExameBean implements Serializable {

    @Inject
    private TipoExameService tipoexameService;

    private TipoExame tipoExame = new TipoExame();
    private List<TipoExame> lista;

    @PostConstruct
    public void init() {
        listar();
    }

    public void novo() {
        this.tipoExame = new TipoExame();
        this.tipoExame.setAtivo(true);
        this.tipoExame.setValorBase(10.0); // Defina um valor padrão ou garanta o input no XHTML
    }

    public void salvar() {
        tipoexameService.salvar(tipoExame);
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Tipo de Exame salvo!"));
        listar();
        novo();
    }

    public void prepararEdicao(TipoExame t) {
        this.tipoExame = t;
    }

    public void listar() {
        lista = tipoexameService.listarTodos();
    }

    public TipoExame getTipoExame() {
        return tipoExame;
    }

    public void setTipoExame(TipoExame tipoExame) {
        this.tipoExame = tipoExame;
    }

    public List<TipoExame> getLista() {
        return lista;
    }
}
