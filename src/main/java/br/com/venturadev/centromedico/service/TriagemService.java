/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.enuns.StatusConsulta;
import br.com.venturadev.centromedico.model.Triagem;
import br.com.venturadev.centromedico.model.Consulta;
import br.com.venturadev.centromedico.repositories.ConsultaRepository;
import br.com.venturadev.centromedico.repositories.TriagemRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;

@Stateless
public class TriagemService {

    @Inject
    private TriagemRepository triagemRepository;

    @Inject
    private ConsultaRepository consultaRepository;

    @Transactional
    public void registrarTriagem(Triagem triagem) {
        // 1. Validação básica: Garantir que há uma consulta vinculada
        if (triagem.getConsulta() == null) {
            throw new RuntimeException("Não é possível realizar triagem sem uma consulta vinculada.");
        }

        // 2. Definir a data/hora oficial da triagem
        triagem.setDataRegistro(LocalDateTime.now());

        // 3. Persistir os dados da triagem
        triagemRepository.salvar(triagem);

        // 4. Regra de Negócio: Atualizar o status da Consulta
        // Ao finalizar a triagem, o paciente sai da fila da enfermagem 
        // e entra na fila de espera do médico.
        Consulta consulta = triagem.getConsulta();
        consulta.setStatus(StatusConsulta.EM_ANDAMENTO);
        
        consultaRepository.salvar(consulta);
    }

    public Triagem buscarPorConsulta(Long consultaId) {
        return triagemRepository.buscarPorConsulta(consultaId);
    }
}