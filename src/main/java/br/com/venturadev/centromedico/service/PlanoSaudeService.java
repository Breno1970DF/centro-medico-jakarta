/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;

import br.com.venturadev.centromedico.model.PlanoSaude;
import br.com.venturadev.centromedico.repositories.PlanoSaudeRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class PlanoSaudeService {
    @Inject
    private PlanoSaudeRepository planoSaudeRepository;

    public void salvar(PlanoSaude plano) {
        planoSaudeRepository.salvar(plano);
    }

    public List<PlanoSaude> buscarTodos() {
        return planoSaudeRepository.listarTodos();
    }
}