/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Administrativo;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class AdministrativoRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Administrativo admin) {
        if (admin.getId() == null) {
            em.persist(admin);
        } else {
            em.merge(admin);
        }
    }

    public List<Administrativo> listarTodos() {
        return em.createQuery("SELECT a FROM Administrativo a ORDER BY a.nome", Administrativo.class)
                 .getResultList();
    }

    public void excluir(Long id) {
        Administrativo admin = em.find(Administrativo.class, id);
        if (admin != null) {
            em.remove(admin);
        }
    }
}