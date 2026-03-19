/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Equipamento;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class EquipamentoRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Equipamento equipamento) {
        if (equipamento.getId() == null) {
            em.persist(equipamento);
        } else {
            em.merge(equipamento);
        }
    }

    public List<Equipamento> listarTodos() {
        return em.createQuery("SELECT e FROM Equipamento e ORDER BY e.patrimonio", Equipamento.class)
                 .getResultList();
    }

    public void excluir(Long id) {
        Equipamento e = em.find(Equipamento.class, id);
        if (e != null) em.remove(e);
    }
}