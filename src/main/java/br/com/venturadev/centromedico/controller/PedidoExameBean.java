/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.PedidoExame;
import br.com.venturadev.centromedico.model.Consulta;
import br.com.venturadev.centromedico.model.Paciente;
import br.com.venturadev.centromedico.service.PedidoExameService;
import br.com.venturadev.centromedico.service.ConsultaService;
import br.com.venturadev.centromedico.service.MedicoService;
import br.com.venturadev.centromedico.service.PacienteService;
import br.com.venturadev.centromedico.service.TipoExameService;
import br.com.venturadev.centromedico.service.TriagemService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class PedidoExameBean implements Serializable {

    @Inject
    private PedidoExameService pedidoExameService;
    @Inject
    private ConsultaService consultaService;
    @Inject
    private MedicoService medicoService;
    @Inject
    PacienteService pacienteService;
    @Inject
    TriagemService triagemService;
    @Inject
    TipoExameService tipoExameService;

    private Long consultaId;
    private PedidoExame pedido = new PedidoExame();
    private List<PedidoExame> pedidosAnteriores;
    private Long pacienteId;
    private Paciente pacient;
    private List<Paciente> paciente;

    public void inicializar() {
        if (consultaId != null) {
            Consulta c = consultaService.buscarConsultaId(consultaId);
            if (c != null) {
                this.pedido.setProntuario(c.getPaciente().getProntuario());
                this.pedido.setAutor(c.getMedico());
                this.pedido.setConsulta(c);
                this.pedido.setUrgente(Boolean.TRUE);
            }
        }
    }

    public void salvar() {
        try {
            pedidoExameService.emitirPedido(pedido);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Pedido de Exame Gerado!"));
           
            this.pedido = new PedidoExame(); // Reseta para novo pedido
            inicializar(); // Revincula médico/paciente
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao emitir."));
        }
    }

    
    // Getters e Setters
    public Long getConsultaId() {
        return consultaId;
    }

    public void setConsultaId(Long consultaId) {
        this.consultaId = consultaId;
    }

    public PedidoExame getPedido() {
        return pedido;
    }

    public List<PedidoExame> getPedidosAnteriores() {
        return pedidosAnteriores;
    }

    public PedidoExameService getPedidoExameService() {
        return pedidoExameService;
    }

    public void setPedidoExameService(PedidoExameService pedidoExameService) {
        this.pedidoExameService = pedidoExameService;
    }

    public ConsultaService getConsultaService() {
        return consultaService;
    }

    public void setConsultaService(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    public MedicoService getMedicoService() {
        return medicoService;
    }

    public void setMedicoService(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    public PacienteService getPacienteService() {
        return pacienteService;
    }

    public void setPacienteService(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    public TriagemService getTriagemService() {
        return triagemService;
    }

    public void setTriagemService(TriagemService triagemService) {
        this.triagemService = triagemService;
    }

    public TipoExameService getTipoExameService() {
        return tipoExameService;
    }

    public void setTipoExameService(TipoExameService tipoExameService) {
        this.tipoExameService = tipoExameService;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public List<Paciente> getPaciente() {
        return paciente;
    }

    public void setPaciente(List<Paciente> paciente) {
        this.paciente = paciente;
    }

    public Paciente getPacient() {
        return pacient;
    }

    public void setPacient(Paciente pacient) {
        this.pacient = pacient;
    }
    
}
