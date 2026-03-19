/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.ItemFatura;
import br.com.venturadev.centromedico.model.Fatura;
import br.com.venturadev.centromedico.repositories.ItemFaturaRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class ItemFaturaService {

    @Inject private ItemFaturaRepository faturaRepository;
    @PersistenceContext private EntityManager em;

    @Transactional
    public void adicionarItem(ItemFatura item) {
    if (item.getFatura() == null || item.getFatura().getId() == null) {
        throw new RuntimeException("O item deve estar vinculado a uma fatura válida.");
    }
    faturaRepository.salvar(item);
}
    public void removerItem(Long id, Long faturaId) {
        faturaRepository.excluir(id);
        atualizarTotalFatura(faturaId);
    }

    private void atualizarTotalFatura(Long faturaId) {
        // Recalcula o total somando os itens e atualiza a Fatura
        Double total = em.createQuery("SELECT SUM(i.valor) FROM ItemFatura i WHERE i.fatura.id = :fid", Double.class)
                         .setParameter("fid", faturaId)
                         .getSingleResult();
        
        Fatura f = em.find(Fatura.class, faturaId);
        f.setValorTotal((float) (total != null ? total : 0.0));
        em.merge(f);
    }

    public List<ItemFatura> listarPorFatura(Long faturaId) {
        return faturaRepository.listarPorFatura(faturaId);
    }
    
    
}