/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.TipoExame;
import br.com.venturadev.centromedico.repositories.TipoExameRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class TipoExameService {

    @Inject
    private TipoExameRepository TipoexameRepository;

    @Transactional
    public void salvar(TipoExame tipo) {
        if (tipo.getInstrucoesPreparacao() != null) {
            tipo.setInstrucoesPreparacao(tipo.getInstrucoesPreparacao().toUpperCase());
        }
        TipoexameRepository.salvar(tipo);
    }

    public List<TipoExame> listarTodos() {
        return TipoexameRepository.listarAtivos();
    }
}