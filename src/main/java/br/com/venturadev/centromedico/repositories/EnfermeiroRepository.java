/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Enfermeiro;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class EnfermeiroRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Enfermeiro enfermeiro) {
        if (enfermeiro.getId() == null) {
            em.persist(enfermeiro);
        } else {
            em.merge(enfermeiro);
        }
    }

    public List<Enfermeiro> listarTodos() {
        return em.createQuery("SELECT e FROM Enfermeiro e ORDER BY e.nome", Enfermeiro.class)
                 .getResultList();
    }

    public Enfermeiro buscarPorId(Long id) {
        return em.find(Enfermeiro.class, id);
    }
}