/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Administrativo;
import br.com.venturadev.centromedico.repositories.AdministrativoRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class AdministrativoService {

    @Inject
    private AdministrativoRepository administrativoRepository;

    @Transactional
    public void salvar(Administrativo admin) {
        // Regra: Administrativos sempre entram com status ativo por padrão
        administrativoRepository.salvar(admin);
    }

    public List<Administrativo> listarTodos() {
        return administrativoRepository.listarTodos();
    }
    
    public void excluir(Long id) {
        administrativoRepository.excluir(id);
    }
}