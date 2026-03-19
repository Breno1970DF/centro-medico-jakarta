/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;


import br.com.venturadev.centromedico.model.Consulta;
import br.com.venturadev.centromedico.model.Medico;
import br.com.venturadev.centromedico.model.Paciente;
import br.com.venturadev.centromedico.service.ConsultaService;
import br.com.venturadev.centromedico.service.MedicoService;
import br.com.venturadev.centromedico.service.PacienteService;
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
public class ConsultaBean implements Serializable {

    @Inject private ConsultaService consultaService;
    @Inject private PacienteService pacienteService;
    @Inject private MedicoService medicoService;

    private Consulta consulta = new Consulta();
    private List<Consulta> consultas = new ArrayList<>();
    private List<Paciente> pacientes;
    private List<Medico> medicos;

    @PostConstruct
    public void init() {
        listar();
        pacientes = pacienteService.buscarTodos();
        medicos = medicoService.listarTodos();
    }

    public void novo() {
        this.consulta = new Consulta();
    }

    public void salvar() {
        try {
            consultaService.agendar(consulta);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Agendado com sucesso!"));
            novo();
            listar();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage()));
        }
    }

    public void listar() {
        consultas = consultaService.listarTodas();
    }

    
    // Getters e Setters...

    public ConsultaService getConsultaService() {
        return consultaService;
    }

    public void setConsultaService(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    public PacienteService getPacienteService() {
        return pacienteService;
    }

    public void setPacienteService(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    public MedicoService getMedicoService() {
        return medicoService;
    }

    public void setMedicoService(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public void setPacientes(List<Paciente> pacientes) {
        this.pacientes = pacientes;
    }

    public List<Medico> getMedicos() {
        return medicos;
    }

    public void setMedicos(List<Medico> medicos) {
        this.medicos = medicos;
    }
    
    
}