/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.ItemFatura;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ItemFaturaRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(ItemFatura item) {
        if (item.getId() == null) {
            em.persist(item);
        } else {
            em.merge(item);
        }
    }

    public List<ItemFatura> listarPorFatura(Long faturaId) {
        return em.createQuery("SELECT i FROM ItemFatura i WHERE i.fatura.id = :faturaId", ItemFatura.class)
                 .setParameter("faturaId", faturaId)
                 .getResultList();
    }

    public void excluir(Long id) {
        ItemFatura item = em.find(ItemFatura.class, id);
        if (item != null) {
            em.remove(item);
        }
    }
}