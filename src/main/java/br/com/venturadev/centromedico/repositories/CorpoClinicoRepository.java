/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;

import br.com.venturadev.centromedico.model.CorpoClinico;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class CorpoClinicoRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(CorpoClinico profissional) {
        if (profissional.getId() == null) {
            em.persist(profissional);
        } else {
            em.merge(profissional);
        }
    }

    public List<CorpoClinico> listarProfissionaisClinicos() {
        // O JPA entende que deve buscar Medico e Enfermeiro, pois estendem CorpoClinico
        return em.createQuery("SELECT c FROM CorpoClinico c ORDER BY c.nome", CorpoClinico.class)
                .getResultList();
    }
}
