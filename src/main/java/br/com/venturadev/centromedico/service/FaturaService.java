/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.enuns.StatusFatura;
import br.com.venturadev.centromedico.model.Fatura;
import br.com.venturadev.centromedico.repositories.FaturaRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class FaturaService {

    @Inject
    private FaturaRepository faturaRepository;

    public void emitirFatura(Fatura fatura) {
        if (fatura.getId() == null) {
            fatura.setDataEmissao(LocalDateTime.MIN);
            fatura.setStatus(StatusFatura.GLOSADA);
        }
        faturaRepository.salvar(fatura);
    }

    public void baixarFatura(Fatura fatura) {
        fatura.setStatus(StatusFatura.PAGA);
        fatura.setDataVencimento(LocalDate.now());
        faturaRepository.salvar(fatura);
    }

    public List<Fatura> listarTodas() {
        return faturaRepository.listarTodas();
    }
}