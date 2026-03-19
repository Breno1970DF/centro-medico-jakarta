/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;



import br.com.venturadev.centromedico.model.Paciente;
import br.com.venturadev.centromedico.repositories.PacienteRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
@Transactional
public class PacienteService {

    @Inject
    private PacienteRepository pacienteRepository;

    public void registrarPaciente(Paciente paciente) {
        // Regra: Validar elegibilidade se houver plano
        if (paciente.getPlanoSaude() != null && !paciente.getPlanoSaude().isAtivo()) {
            throw new RuntimeException("Não é possível cadastrar paciente com plano inativo.");
        }
        pacienteRepository.salvar(paciente);
    }

    public List<Paciente> buscarTodos() {
        return pacienteRepository.listarTodos();
    }
    public Paciente buscarPorId(Long id){
        return pacienteRepository.buscarPorId(id);
    }
}