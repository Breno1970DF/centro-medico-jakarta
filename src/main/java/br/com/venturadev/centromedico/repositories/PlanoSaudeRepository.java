/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.PlanoSaude;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class PlanoSaudeRepository {
    @PersistenceContext
    private EntityManager em;

    public void salvar(PlanoSaude plano) {
        if (plano.getId() == null) em.persist(plano);
        else em.merge(plano);
    }

    public List<PlanoSaude> listarTodos() {
        // JOIN FETCH evita o problema de LazyInitializationException na View
        return em.createQuery("SELECT p FROM PlanoSaude p JOIN FETCH p.convenio", PlanoSaude.class).getResultList();
    }
}