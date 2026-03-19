/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.repositories;



import br.com.venturadev.centromedico.model.Consulta;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ConsultaRepository {

    @PersistenceContext
    private EntityManager em;

    public void salvar(Consulta consulta) {
        if (consulta.getId() == null) {
            em.persist(consulta);
        } else {
            em.merge(consulta);
        }
    }

    public List<Consulta> listarTodas() {
        return em.createQuery("SELECT c FROM Consulta c ORDER BY c.dataHora DESC", Consulta.class)
                 .getResultList();
    }

    public List<Consulta> listarPendentesTriagem() {
        return em.createQuery("SELECT c FROM Consulta c WHERE c.status = 'AGENDADA' ORDER BY c.dataHora ASC", Consulta.class)
                 .getResultList();
    }
    public Consulta buscarConsultaPorId(Long id){
        return em.find(Consulta.class, id);
    }
}