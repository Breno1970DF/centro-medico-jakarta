/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.Funcionario;
import br.com.venturadev.centromedico.service.FuncionarioService;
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
public class FuncionarioBean implements Serializable {

    @Inject
    private FuncionarioService funcionarioService;

    private Funcionario funcionario = new Funcionario();
    private List<Funcionario> funcionarios;

    @PostConstruct
    public void init() {
        listar();
    }

    public void listar() {
        funcionarios = funcionarioService.listarTodos();
    }

    public void novo() {
        this.funcionario = new Funcionario();
    }

    public void salvar() {
        try {
            funcionarioService.salvar(funcionario);
            novo();
            listar();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Sucesso", "Dados do colaborador salvos!"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Falha ao persistir dados."));
        }
    }

    // Getters e Setters...
    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public FuncionarioService getFuncionarioService() {
        return funcionarioService;
    }

    public void setFuncionarioService(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }
    
}
