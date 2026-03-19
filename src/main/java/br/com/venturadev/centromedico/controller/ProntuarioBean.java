/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Prontuario;
import br.com.venturadev.centromedico.model.Paciente;
import br.com.venturadev.centromedico.service.ProntuarioService;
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
public class ProntuarioBean implements Serializable {

    @Inject
    private ProntuarioService prontuarioService;

    private Prontuario prontuario = new Prontuario();
    private Paciente pacienteSelecionado;
    private List<Prontuario> historico;

    public void novoRegistro(Paciente p) {
        this.pacienteSelecionado = p;
        this.prontuario = new Prontuario();
        this.prontuario.setPaciente(p);
        carregarHistorico();
    }

    public void salvar() {
        try {
            prontuarioService.registrarEvolucao(prontuario);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Evolução registrada com sucesso!"));
            carregarHistorico();
            this.prontuario = new Prontuario();
            this.prontuario.setPaciente(pacienteSelecionado);
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao salvar prontuário."));
        }
    }

    public void carregarHistorico() {
        if (pacienteSelecionado != null) {
            historico = prontuarioService.historicoDoPaciente(pacienteSelecionado.getId());
        }
    }

    // Getters e Setters
    public Prontuario getProntuario() {
        return prontuario;
    }

    public List<Prontuario> getHistorico() {
        return historico;
    }

    public Paciente getPacienteSelecionado() {
        return pacienteSelecionado;
    }
}
