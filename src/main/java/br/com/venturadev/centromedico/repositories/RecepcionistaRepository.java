/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Recepcionista;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class RecepcionistaRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Recepcionista recepcionista) {
        if (recepcionista.getId() == null) {
            em.persist(recepcionista);
        } else {
            em.merge(recepcionista);
        }
    }

    public List<Recepcionista> listarTodas() {
        return em.createQuery("SELECT r FROM Recepcionista r ORDER BY r.nome", Recepcionista.class)
                 .getResultList();
    }

    public void remover(Long id) {
        Recepcionista r = em.find(Recepcionista.class, id);
        if (r != null) em.remove(r);
    }
}