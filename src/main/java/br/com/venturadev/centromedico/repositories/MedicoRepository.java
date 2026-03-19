/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Medico;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class MedicoRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Medico medico) {
        if (medico.getId() == null) {
            em.persist(medico);
        } else {
            em.merge(medico);
        }
    }

    public List<Medico> listarTodos() {
    // Para @ElementCollection, usamos JOIN simples ou deixamos o JPA carregar
    // Se quiser evitar o LazyInitialization fora do Repository, use JOIN:
    return em.createQuery("SELECT DISTINCT m FROM Medico m LEFT JOIN m.especialidades e ORDER BY m.nome", Medico.class)
             .getResultList();
}
    public Medico buscarPorId(Long id) {
        return em.find(Medico.class, id);
    }

    public void excluir(Long id) {
        Medico m = buscarPorId(id);
        if (m != null) {
            em.remove(m);
        }
    }
}