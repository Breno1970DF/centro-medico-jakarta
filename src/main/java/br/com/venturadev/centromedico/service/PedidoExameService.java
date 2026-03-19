/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.PedidoExame;
import br.com.venturadev.centromedico.repositories.PedidoExameRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class PedidoExameService {

    @Inject
    private PedidoExameRepository pedidoExameRepository;

    @Transactional
    public void emitirPedido(PedidoExame pedido) {
        if (pedido.getId() == null) {
            pedido.setDataRegistro(LocalDateTime.now());
            pedido.setUrgente(true);
        }
        pedidoExameRepository.salvar(pedido);
    }

    public List<PedidoExame> buscarHistorico(Long pacienteId) {
        return pedidoExameRepository.listarPorPaciente(pacienteId);
    }
}