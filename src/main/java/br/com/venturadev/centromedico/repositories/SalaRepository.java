/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Sala;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class SalaRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Sala sala) {
        if (sala.getId() == null) {
            em.persist(sala);
        } else {
            em.merge(sala);
        }
    }

    public List<Sala> listarTodas() {
        return em.createQuery("SELECT s FROM Sala s ORDER BY s.numero", Sala.class)
                 .getResultList();
    }

    public void excluir(Long id) {
        Sala sala = em.find(Sala.class, id);
        if (sala != null) em.remove(sala);
    }
    
    public Sala buscarSalaPorId(Long id){
        return em.find(Sala.class, id);
    }
}