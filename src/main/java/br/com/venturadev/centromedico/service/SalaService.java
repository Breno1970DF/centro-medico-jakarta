/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.enuns.TipoSala;
import br.com.venturadev.centromedico.model.Sala;
import br.com.venturadev.centromedico.repositories.SalaRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class SalaService {

    @Inject
    private SalaRepository salaRepository;

    @Transactional
    public void salvar(Sala sala) {
        // Regra: Garantir que o nome da sala esteja sempre em maiúsculas
        if (sala.getTipo()!= null) {
            
        }
        salaRepository.salvar(sala);
    }

    public List<Sala> listarTodas() {
        return salaRepository.listarTodas();
    }
    
    public Sala buscarSalaId(Long id){
        if (id == null) {
            return null;
        }
        return salaRepository.buscarSalaPorId(id);
    }
}