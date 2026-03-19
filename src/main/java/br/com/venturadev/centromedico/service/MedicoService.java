/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Medico;
import br.com.venturadev.centromedico.repositories.MedicoRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class MedicoService {

    @Inject
    private MedicoRepository medicoRepository;

    @Transactional
    public void salvar(Medico medico) {
        // Regra: CRM sempre em letras maiúsculas
        if (medico.getCrm()!= null) {
            medico.setCrm(medico.getCrm().toUpperCase());
        }
        
        // Regra: CPF apenas números
        if (medico.getCpf() != null) {
            medico.setCpf(medico.getCpf().replaceAll("[^0-9]", ""));
        }

        medicoRepository.salvar(medico);
    }

    public List<Medico> listarTodos() {
        return medicoRepository.listarTodos();
    }
    
    public Medico buscarPoId(Long id){
        return medicoRepository.buscarPorId(id);
    }
}