/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.TipoExame;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class TipoExameRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(TipoExame tipo) {
        if (tipo.getId() == null) {
            em.persist(tipo);
        } else {
            em.merge(tipo);
        }
    }

    public List<TipoExame> listarAtivos() {
        return em.createQuery("SELECT t FROM TipoExame t WHERE t.ativo = true ORDER BY t.nome", TipoExame.class)
                 .getResultList();
    }

    public void excluir(Long id) {
        TipoExame t = em.find(TipoExame.class, id);
        if (t != null) t.setAtivo(false); // Soft delete para manter histórico
    }
}