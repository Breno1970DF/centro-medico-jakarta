/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

@Entity
@Table(name = "medicamentos", indexes = {
    @Index(name = "idx_med_nome", columnList = "nome_comercial"),
    @Index(name = "idx_med_principio", columnList = "principio_ativo")
})
public class Medicamento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome comercial é obrigatório")
    @Column(name = "nome_comercial", nullable = false)
    private String nomeComercial;

    @NotBlank(message = "O princípio ativo deve ser informado")
    @Column(name = "principio_ativo", nullable = false)
    private String principioAtivo;

    @NotBlank(message = "A dosagem (ex: 500mg) é necessária")
    @Column(nullable = false)
    private String dosagem;

    public Medicamento() {
    }

    // --- Métodos de Conveniência ---
    /**
     * Retorna o nome completo formatado para exibição em receitas e telas.
     */
    public String getNomeCompleto() {
        return String.format("%s (%s) - %s", nomeComercial, principioAtivo, dosagem);
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeComercial() {
        return nomeComercial;
    }

    public void setNomeComercial(String nomeComercial) {
        this.nomeComercial = nomeComercial;
    }

    public String getPrincipioAtivo() {
        return principioAtivo;
    }

    public void setPrincipioAtivo(String principioAtivo) {
        this.principioAtivo = principioAtivo;
    }

    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    @Override
    public String toString() {
        return getNomeCompleto();
    }
}
