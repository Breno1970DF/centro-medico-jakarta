/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Fatura;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class FaturaRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Fatura fatura) {
        if (fatura.getId() == null) {
            em.persist(fatura);
        } else {
            em.merge(fatura);
        }
    }

    public List<Fatura> listarTodas() {
        return em.createQuery("SELECT f FROM Fatura f JOIN FETCH f.consulta c ORDER BY f.dataVencimento DESC", Fatura.class)
                 .getResultList();
    }

    public List<Fatura> listarPendentes() {
        return em.createQuery("SELECT f FROM Fatura f WHERE f.status = 'PENDENTE' ORDER BY f.dataVencimento ASC", Fatura.class)
                 .getResultList();
    }
}