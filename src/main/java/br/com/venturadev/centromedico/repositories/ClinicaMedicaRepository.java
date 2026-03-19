/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;



import br.com.venturadev.centromedico.model.ClinicaMedica;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ClinicaMedicaRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(ClinicaMedica atendimento) {
        if (atendimento.getId() == null) {
            em.persist(atendimento);
        } else {
            em.merge(atendimento);
        }
    }

    public List<ClinicaMedica> listarAtendimentosDoDia() {
        return em.createQuery("SELECT c FROM ClinicaMedica c " +
                             "JOIN FETCH c.paciente " +
                             "JOIN FETCH c.medico " +
                             "LEFT JOIN FETCH c.tipoExame " +
                             "ORDER BY c.id DESC", ClinicaMedica.class)
                 .getResultList();
    }
}