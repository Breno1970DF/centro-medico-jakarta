/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;

import br.com.venturadev.centromedico.model.Triagem;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

@Stateless
public class TriagemRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Triagem triagem) {
        if (triagem.getId() == null) {
            em.persist(triagem);
        } else {
            em.merge(triagem);
        }
    }

    public Triagem buscarPorConsulta(Long consultaId) {
        try {
            return em.createQuery("SELECT t FROM Triagem t WHERE t.consulta.id = :id", Triagem.class)
                     .setParameter("id", consultaId)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}