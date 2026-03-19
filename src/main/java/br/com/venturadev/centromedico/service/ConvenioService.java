/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Convenio;
import br.com.venturadev.centromedico.repositories.ConvenioRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class ConvenioService {

    @Inject
    private ConvenioRepository convenioRepository;

    @Transactional
    public void salvar(Convenio convenio) {
        // Aqui você poderia adicionar validação de CNPJ antes de persistir
        convenioRepository.salvar(convenio);
    }

    public List<Convenio> buscarTodos() {
        return convenioRepository.listarTodos();
    }
}