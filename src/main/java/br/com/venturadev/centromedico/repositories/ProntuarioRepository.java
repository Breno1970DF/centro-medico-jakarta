/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Prontuario;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ProntuarioRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Prontuario prontuario) {
        if (prontuario.getId() == null) {
            em.persist(prontuario);
        } else {
            em.merge(prontuario);
        }
    }

    public List<Prontuario> listarPorPaciente(Long pacienteId) {
        return em.createQuery("SELECT p FROM Prontuario p WHERE p.paciente.id = :pacId ORDER BY p.dataEvolucao DESC", Prontuario.class)
                 .setParameter("pacId", pacienteId)
                 .getResultList();
    }

    public Prontuario buscarPorId(Long id) {
        return em.find(Prontuario.class, id);
    }
}
