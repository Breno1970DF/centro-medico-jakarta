/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;



import br.com.venturadev.centromedico.model.Recepcionista;
import br.com.venturadev.centromedico.repositories.RecepcionistaRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class RecepcionistaService {

    @Inject
    private RecepcionistaRepository recepcionistaRepository;

    @Transactional
    public void salvar(Recepcionista recepcionista) {
        // Aqui você pode adicionar lógica de validação de CPF ou turno
        recepcionistaRepository.salvar(recepcionista);
    }

    public List<Recepcionista> listarTodas() {
        return recepcionistaRepository.listarTodas();
    }
}