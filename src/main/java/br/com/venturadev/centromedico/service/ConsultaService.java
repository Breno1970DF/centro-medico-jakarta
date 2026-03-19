/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.enuns.StatusConsulta;
import br.com.venturadev.centromedico.model.Consulta;
import br.com.venturadev.centromedico.repositories.ConsultaRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class ConsultaService {

    @Inject
    private ConsultaRepository consultaRepository;

    @Transactional
    public void agendar(Consulta consulta) {
        if (consulta.getId() == null) {
            consulta.setStatus(StatusConsulta.AGENDADA);
        }
        consultaRepository.salvar(consulta);
    }

    public List<Consulta> listarTodas() {
        return consultaRepository.listarTodas();
    }

    public List<Consulta> listarConsultasParaTriagem() {
        return consultaRepository.listarPendentesTriagem();
    }
    public Consulta buscarConsultaId(Long id){
        return consultaRepository.buscarConsultaPorId(id);
}
    
}