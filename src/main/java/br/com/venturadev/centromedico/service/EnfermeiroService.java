/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Enfermeiro;
import br.com.venturadev.centromedico.repositories.EnfermeiroRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class EnfermeiroService {

    @Inject
    private EnfermeiroRepository enfermeiroRepository;

    @Transactional
    public void salvar(Enfermeiro e) {
        // Regra: COREN/Registro em caixa alta
        if (e.getRegistroProfissional() != null) {
            e.setRegistroProfissional(e.getRegistroProfissional().toUpperCase());
        }
        enfermeiroRepository.salvar(e);
    }

    public List<Enfermeiro> listarTodos() {
        return enfermeiroRepository.listarTodos();
    }
    
    public Enfermeiro buscarPorId(Long id) {
        if (id == null) {
            return null;
        }
        return enfermeiroRepository.buscarPorId(id);
    }
}