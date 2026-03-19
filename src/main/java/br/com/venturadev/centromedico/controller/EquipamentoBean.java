/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.enuns.StatusEquipamento;
import br.com.venturadev.centromedico.model.Equipamento;
import br.com.venturadev.centromedico.model.Sala;
import br.com.venturadev.centromedico.service.EquipamentoService;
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
public class EquipamentoBean implements Serializable {

    @Inject
    private EquipamentoService equipamentoService;
    
    @Inject
    private SalaService salaService;
    private List<Sala> salasDisponiveis;

    private Equipamento equipamento = new Equipamento();
    private List<Equipamento> lista;
    private Long salaIdSelecionada; // Atributo temporário
    private Long buscarSalaIdNum;

    @PostConstruct
    public void init() {
        listar();
        this.salasDisponiveis = salaService.listarTodas();
    }

    public void novo() {
        this.equipamento = new Equipamento();
        this.equipamento.setSala(new Sala());
    }

    public void salvar() {
        try {
            
            
            equipamentoService.salvar(equipamento);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Equipamento registrado!"));
            listar();
            novo();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao salvar."));
        }
    }

    public void prepararEdicao(Equipamento e) {
        this.equipamento = e;
    if (e.getSala() != null) {
        this.salaIdSelecionada = e.getSala().getId();
    }
    
    }

    public void listar() {
        lista = equipamentoService.listarTodos();
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(Equipamento equipamento) {
        this.equipamento = equipamento;
    }

    public List<Equipamento> getLista() {
        return lista;
    }
    
    public StatusEquipamento[] getStatusList(){
        return StatusEquipamento.values();
    }

    public EquipamentoService getEquipamentoService() {
        return equipamentoService;
    }

    public void setEquipamentoService(EquipamentoService equipamentoService) {
        this.equipamentoService = equipamentoService;
    }

    public SalaService getSalaService() {
        return salaService;
    }

    public void setSalaService(SalaService salaService) {
        this.salaService = salaService;
    }

    public List<Sala> getSalasDisponiveis() {
        return salasDisponiveis;
    }

    public void setSalasDisponiveis(List<Sala> salasDisponiveis) {
        this.salasDisponiveis = salasDisponiveis;
    }

    public Long getSalaIdSelecionada() {
        return salaIdSelecionada;
    }

    public void setSalaIdSelecionada(Long salaIdSelecionada) {
        this.salaIdSelecionada = salaIdSelecionada;
    }
    
}
