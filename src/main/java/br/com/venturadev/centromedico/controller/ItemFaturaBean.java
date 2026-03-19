/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.controller;

import br.com.venturadev.centromedico.model.ItemFatura;
import br.com.venturadev.centromedico.model.Fatura;
import br.com.venturadev.centromedico.service.ItemFaturaService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ItemFaturaBean implements Serializable {

    @Inject
    private ItemFaturaService itemFaturaService;

    private Fatura faturaSelecionada;
    private ItemFatura novoItem = new ItemFatura();
    private List<ItemFatura> itens;

    public void carregarItens(Fatura f) {
        this.faturaSelecionada = f;
        this.itens = itemFaturaService.listarPorFatura(f.getId());
        
        if (novoItem == null) {
        novoItem = new ItemFatura();
    }

    }

    public void adicionar() {
    try {
        // O ERRO OCORRE SE ESTA LINHA FOR ESQUECIDA:
        if (faturaSelecionada == null) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Nenhuma fatura selecionada!"));
            return;
        }

        // Vincula o pai ao filho
        novoItem.setFatura(faturaSelecionada); 
        
        itemFaturaService.adicionarItem(novoItem);
        
        // ... restante da lógica
    } catch (Exception e) {
        // trata erro
    }
}

    public void excluir(ItemFatura item) {
        itemFaturaService.removerItem(item.getId(), faturaSelecionada.getId());
        carregarItens(faturaSelecionada);
    }

    // Getters e Setters...
    public ItemFatura getNovoItem() {
        return novoItem;
    }

    public List<ItemFatura> getItens() {
        return itens;
    }

    public Fatura getFaturaSelecionada() {
        return faturaSelecionada;
    }

    public ItemFaturaService getItemFaturaService() {
        return itemFaturaService;
    }

    public void setItemFaturaService(ItemFaturaService itemFaturaService) {
        this.itemFaturaService = itemFaturaService;
    }
    
}
