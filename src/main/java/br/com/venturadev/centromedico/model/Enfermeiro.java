/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "enfermeiros")
@PrimaryKeyJoinColumn(name = "id_corpo_clinico")
public class Enfermeiro extends CorpoClinico implements Serializable {

    @Column(name = "coren", nullable = false, unique = true, length = 20)
    private String coren;

    public Enfermeiro() {
        super();
    }

    // --- Métodos de Negócio (Lógica de Serviço/JTA) ---
    /**
     * Inicia o processo de triagem para uma consulta específica.
     *
     * @param consulta A consulta que aguarda triagem.
     * @return Um novo objeto Triagem vinculado ao enfermeiro.
     */
    public Triagem realizarTriagem(Consulta consulta) {
        Triagem novaTriagem = new Triagem();
        novaTriagem.setEnfermeiroResponsavel(this);
        novaTriagem.setConsulta(consulta);
        // Lógica adicional para atualizar o status da consulta para "EM_TRIAGEM"
        return novaTriagem;
    }

    /**
     * Registra a administração de um medicamento prescrito.
     *
     * @param prescricao A prescrição médica autorizadora.
     */
    public void administrarMedicamento(Prescricao prescricao) {
        // Lógica para registrar data/hora da aplicação e checagem do medicamento
        System.out.println("Medicamento administrado pelo COREN: " + this.coren);
    }

    // --- Getters e Setters ---
    public String getCoren() {
        return coren;
    }

    public void setCoren(String coren) {
        this.coren = coren;
    }
}
