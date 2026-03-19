/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Prontuario;
import br.com.venturadev.centromedico.repositories.ProntuarioRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class ProntuarioService {

    @Inject
    private ProntuarioRepository prontuarioRepository;

    @Transactional
    public void registrarEvolucao(Prontuario p) {
        if (p.getId() == null) {
            p.setDataCriacao(LocalDateTime.now());
        }
        prontuarioRepository.salvar(p);
    }

    public List<Prontuario> historicoDoPaciente(Long pacienteId) {
        return prontuarioRepository.listarPorPaciente(pacienteId);
    }
}