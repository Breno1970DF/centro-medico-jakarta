/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.ClinicaMedica;
import br.com.venturadev.centromedico.repositories.ClinicaMedicaRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class ClinicaMedicaService {

    @Inject
    private ClinicaMedicaRepository clinicaMedicaRepository;

    public void registrarAtendimentoCompleto(ClinicaMedica c) {
        // Validações de regra de negócio (ex: não permitir sem paciente)
        if (c.getPaciente() == null || c.getMedico() == null) {
            throw new IllegalArgumentException("Paciente e Médico são obrigatórios.");
        }
        clinicaMedicaRepository.salvar(c);
    }

    public List<ClinicaMedica> listarResumoAtendimentos() {
        return clinicaMedicaRepository.listarAtendimentosDoDia();
    }
}