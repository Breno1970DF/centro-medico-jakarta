/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.PedidoExame;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class PedidoExameRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(PedidoExame pedido) {
        if (pedido.getId() == null) {
            em.persist(pedido);
        } else {
            em.merge(pedido);
        }
    }

    public List<PedidoExame> listarPorPaciente(Long pacienteId) {
        return em.createQuery("SELECT p FROM PedidoExame p WHERE p.paciente.id = :pacId ORDER BY p.dataPedido DESC", PedidoExame.class)
                 .setParameter("pacId", pacienteId)
                 .getResultList();
    }

    public void excluir(Long id) {
        PedidoExame p = em.find(PedidoExame.class, id);
        if (p != null) em.remove(p);
    }
}