/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Consulta;
import br.com.venturadev.centromedico.model.Medico;
import br.com.venturadev.centromedico.model.RegistroClinico;
import br.com.venturadev.centromedico.model.Paciente;
import br.com.venturadev.centromedico.model.Prontuario;
import br.com.venturadev.centromedico.service.ConsultaService;
import br.com.venturadev.centromedico.service.MedicoService;
import br.com.venturadev.centromedico.service.PacienteService;
import br.com.venturadev.centromedico.service.ProntuarioService;
import br.com.venturadev.centromedico.service.RegistroClinicoService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class RegistroClinicoBean implements Serializable {

    @Inject
    private RegistroClinicoService clinicoService;

    @Inject
    private PacienteService pacienteService;

    @Inject
    private MedicoService medicoService;

    @Inject
    private ProntuarioService prontuarioService;

    @Inject
    private ConsultaService consultaService;

    private RegistroClinico registro = new RegistroClinico() {
    };
    private Paciente paciente;
    private Long pacienteId; // Para receber via f:viewParam
    private Medico medico;
    private Long medicoId;
    private Prontuario prontuario;
    private Long prontuarioId;
    private List<Prontuario> historico;

    private Long consultaId;
    private Consulta consulta;

    public void inicializar() {
        if (pacienteId != null && medicoId != null) {
            this.consulta = consultaService.buscarConsultaId(consultaId);
            this.paciente = pacienteService.buscarPorId(pacienteId);
            this.medico = medicoService.buscarPoId(medicoId);
            if (consultaId == null || consultaId == 0) {
                return;
            }

            // Carrega o histórico de consultas deste paciente
            this.historico = (List<Prontuario>) pacienteService.buscarPorId(pacienteId);

            // Prepara a nova evolução vinculando médico e paciente
            this.registro.setConsulta(this.consulta);
            this.prontuario.setPaciente(this.paciente);
            this.registro.setAutor(this.medico);
        }

    }

    public void salvar() {
        try {
            clinicoService.registrar(registro);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Registro Clínico (Sinais Vitais) salvo com sucesso!"));
            this.registro = new RegistroClinico() {
            };
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao processar dados."));
        }
    }

    // Getters e Setters
    public RegistroClinico getRegistro() {
        return registro;
    }

    public void setRegistro(RegistroClinico registro) {
        this.registro = registro;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public RegistroClinicoService getClinicoService() {
        return clinicoService;
    }

    public void setClinicoService(RegistroClinicoService clinicoService) {
        this.clinicoService = clinicoService;
    }

    public PacienteService getPacienteService() {
        return pacienteService;
    }

    public void setPacienteService(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public MedicoService getMedicoService() {
        return medicoService;
    }

    public void setMedicoService(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    public ProntuarioService getProntuarioService() {
        return prontuarioService;
    }

    public void setProntuarioService(ProntuarioService prontuarioService) {
        this.prontuarioService = prontuarioService;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Long getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(Long medicoId) {
        this.medicoId = medicoId;
    }

    public Prontuario getProntuario() {
        return prontuario;
    }

    public void setProntuario(Prontuario prontuario) {
        this.prontuario = prontuario;
    }

    public Long getProntuarioId() {
        return prontuarioId;
    }

    public void setProntuarioId(Long prontuarioId) {
        this.prontuarioId = prontuarioId;
    }

    public List<Prontuario> getHistorico() {
        return historico;
    }

    public void setHistorico(List<Prontuario> historico) {
        this.historico = historico;
    }

    public ConsultaService getConsultaService() {
        return consultaService;
    }

    public void setConsultaService(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    public Long getConsultaId() {
        return consultaId;
    }

    public void setConsultaId(Long consultaId) {
        this.consultaId = consultaId;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

}
