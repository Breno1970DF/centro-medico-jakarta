/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;


import br.com.venturadev.centromedico.model.Funcionario;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class FuncionarioRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Funcionario funcionario) {
        if (funcionario.getId() == null) {
            em.persist(funcionario);
        } else {
            em.merge(funcionario);
        }
    }

    public List<Funcionario> listarTodos() {
        // Retorna todos (Administrativos, Médicos e Enfermeiros)
        return em.createQuery("SELECT f FROM Funcionario f ORDER BY f.nome", Funcionario.class)
                 .getResultList();
    }

    public void excluir(Long id) {
        Funcionario f = em.find(Funcionario.class, id);
        if (f != null) {
            em.remove(f);
        }
    }
}