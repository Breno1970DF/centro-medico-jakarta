/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;

import br.com.venturadev.centromedico.model.Convenio;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ConvenioRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Convenio convenio) {
        if (convenio.getId() == null) {
            em.persist(convenio);
        } else {
            em.merge(convenio);
        }
    }

    public List<Convenio> listarTodos() {
        return em.createQuery("SELECT c FROM Convenio c ORDER BY c.razaoSocial", Convenio.class)
                 .getResultList();
    }

    public Convenio buscarPorId(Long id) {
        return em.find(Convenio.class, id);
    }
    
    public void excluir(Long id) {
        Convenio c = buscarPorId(id);
        if (c != null) em.remove(c);
    }
}