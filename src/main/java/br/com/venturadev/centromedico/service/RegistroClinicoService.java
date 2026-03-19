/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.RegistroClinico;
import br.com.venturadev.centromedico.repositories.RegistroClinicoRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;

@Stateless
public class RegistroClinicoService {

    @Inject
    private RegistroClinicoRepository clinicoRepository;

    @Transactional
    public void registrar(RegistroClinico r) {
        r.setDataRegistro(LocalDateTime.now());
        // Lógica de IMC automática se peso e altura existirem
        
        clinicoRepository.salvar(r);
    }
}