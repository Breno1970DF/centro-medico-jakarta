/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Equipamento;
import br.com.venturadev.centromedico.repositories.EquipamentoRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class EquipamentoService {

    @Inject
    private EquipamentoRepository equipamentoRepository;

    @Transactional
    public void salvar(Equipamento e) {
        // Lógica de negócio: Forçar Serial Number em maiúsculo
        if (e.getPatrimonio()!= null) {
            e.setPatrimonio(e.getPatrimonio().toUpperCase());
        }
        equipamentoRepository.salvar(e);
    }

    public List<Equipamento> listarTodos() {
        return equipamentoRepository.listarTodos();
    }
}