/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.enuns.StatusConsulta;
import br.com.venturadev.centromedico.model.Consulta;
import br.com.venturadev.centromedico.model.Enfermeiro;
import br.com.venturadev.centromedico.model.Triagem;
import br.com.venturadev.centromedico.service.ConsultaService;
import br.com.venturadev.centromedico.service.EnfermeiroService;
import br.com.venturadev.centromedico.service.TriagemService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Named
@ViewScoped
public class TriagemBean implements Serializable {

    @Inject
    private TriagemService triagemService;
    @Inject
    private ConsultaService consultaService;
    @Inject
    private EnfermeiroService enfermeiroService;

    private List<Consulta> consultasPendentes;
    private List<Enfermeiro> enfermeirosAtivos;

    private Consulta consultaSelecionada;
    private Triagem triagem = new Triagem();
    private Long idEnfermeiroLogado;

    @PostConstruct
    public void init() {
        listarPendentes();
        enfermeirosAtivos = enfermeiroService.listarTodos();
    }

    public void listarPendentes() {
        // Busca consultas com status 'AGENDADA'
        consultasPendentes = consultaService.listarTodas();
    }

    public void prepararTriagem() {
        this.triagem = new Triagem();
        this.triagem.setConsulta(consultaSelecionada);
        this.triagem.setDataRegistro(LocalDateTime.MIN);
    }

    public void salvar() {
        try {
            // 1. Busca o objeto completo do enfermeiro pelo ID selecionado no combo
            Enfermeiro enf = enfermeiroService.buscarPorId(idEnfermeiroLogado);
            triagem.setEnfermeiroResponsavel(enf);

            // 2. Salva a triagem
            triagemService.registrarTriagem(triagem);

            // 3. Atualiza o status da consulta para que o médico a veja na fila dele
            consultaSelecionada.setStatus(StatusConsulta.EM_ANDAMENTO);
            consultaService.agendar(consultaSelecionada);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Triagem Concluída", "Paciente encaminhado para o médico."));

            // 4. Limpa o estado para o próximo atendimento
            cancelar();
            listarPendentes();

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao gravar triagem: " + e.getMessage()));
        }
    }

    public void cancelar() {
        this.consultaSelecionada = null;
        this.triagem = new Triagem();
        this.idEnfermeiroLogado = null;
    }

    // Getters e Setters
    public List<Consulta> getConsultasPendentes() {
        return consultasPendentes;
    }

    public List<Enfermeiro> getEnfermeirosAtivos() {
        return enfermeirosAtivos;
    }

    public Consulta getConsultaSelecionada() {
        return consultaSelecionada;
    }

    public void setConsultaSelecionada(Consulta consultaSelecionada) {
        this.consultaSelecionada = consultaSelecionada;
    }

    public Triagem getTriagem() {
        return triagem;
    }

    public Long getIdEnfermeiroLogado() {
        return idEnfermeiroLogado;
    }

    public void setIdEnfermeiroLogado(Long idEnfermeiroLogado) {
        this.idEnfermeiroLogado = idEnfermeiroLogado;
    }
}
