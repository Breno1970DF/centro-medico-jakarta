/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.CorpoClinico;
import br.com.venturadev.centromedico.repositories.CorpoClinicoRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class CorpoClinicoService {

    @Inject
    private CorpoClinicoRepository corpoClinicoRepository;

    @Transactional
    public void salvar(CorpoClinico c) {
        // Lógica de padronização do registro
        if (c.getRegistroProfissional() != null) {
            c.setRegistroProfissional(c.getRegistroProfissional().toUpperCase());
        }
        corpoClinicoRepository.salvar(c);
    }

    public List<CorpoClinico> listarTodos() {
        return corpoClinicoRepository.listarProfissionaisClinicos();
    }
}
