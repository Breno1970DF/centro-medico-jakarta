/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.RegistroClinico;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class RegistroClinicoRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(RegistroClinico registro) {
        if (registro.getId() == null) {
            em.persist(registro);
        } else {
            em.merge(registro);
        }
    }

    public List<RegistroClinico> listarPorPaciente(Long pacienteId) {
        return em.createQuery("SELECT r FROM RegistroClinico r WHERE r.paciente.id = :pacId ORDER BY r.dataRegistro DESC", RegistroClinico.class)
                 .setParameter("pacId", pacienteId)
                 .getResultList();
    }
}