/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Medico;
import br.com.venturadev.centromedico.model.Paciente;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class PacienteRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Paciente paciente) {
        if (paciente.getId() == null) {
            em.persist(paciente);
        } else {
            em.merge(paciente);
        }
    }

    public List<Paciente> listarTodos() {
        return em.createQuery("SELECT p FROM Paciente p LEFT JOIN FETCH p.planoSaude", Paciente.class)
                 .getResultList();
    }

    public Paciente buscarPorId(Long id) {
        return em.find(Paciente.class, id);
    }
    
}