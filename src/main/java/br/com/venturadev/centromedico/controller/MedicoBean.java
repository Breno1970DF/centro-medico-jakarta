/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;


import br.com.venturadev.centromedico.model.Medico;
import br.com.venturadev.centromedico.service.MedicoService;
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
public class MedicoBean implements Serializable {

    @Inject
    private MedicoService service;

    private Medico medico = new Medico();
    private List<Medico> medicos;
    

    @PostConstruct
    public void init() {
        listar();
    }

    public void listar() {
        medicos = service.listarTodos();
    }

    public void novo() {
        this.medico = new Medico();
        // Inicializa a lista de especialidades para evitar NullPointerException no p:chips
        // Inicializa a lista de especialidades para evitar NullPointerException no p:chips
        this.medico.setEspecialidades(new ArrayList<>());
    }

    public void salvar() {
        try {
            service.salvar(medico);
            
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage("Sucesso", "Médico " + medico.getNome() + " cadastrado!"));
                
            novo(); // Limpa o objeto para o próximo cadastro
            listar(); // Atualiza a tabela
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao salvar", e.getMessage()));
        }
    }

    // Getters e Setters
    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
    public List<Medico> getMedicos() { return medicos; }
}