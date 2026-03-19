/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "convenios")
public class Convenio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A Razão Social da operadora é obrigatória")
    @Column(name = "razao_social", nullable = false)
    private String razaoSocial;

    @NotBlank(message = "O CNPJ é obrigatório")
    @Column(unique = true, nullable = false, length = 14)
    private String cnpj;

    @Min(value = 0, message = "O prazo não pode ser negativo")
    @Column(name = "prazo_pagamento_dias")
    private int prazoPagamentoDias = 30; // Padrão de mercado

    // Relacionamento com os Planos de Saúde oferecidos por este convênio
    @OneToMany(mappedBy = "convenio", cascade = CascadeType.ALL)
    private List<PlanoSaude> planos = new ArrayList<>();

    public Convenio() {
    }

    // --- Métodos de Negócio ---
    /**
     * Valida se o convênio está ativo e se o paciente possui cobertura.
     *
     * @param paciente O paciente a ser validado.
     * @return true se elegível, false caso contrário.
     */
    public boolean validarElegibilidade(Paciente paciente) {
        // Lógica: Verifica se o paciente tem um plano ativo vinculado a este convênio
        if (paciente.getPlanoSaude() == null) {
            return false;
        }

        return paciente.getPlanoSaude().getConvenio().equals(this)
                && paciente.getPlanoSaude().isAtivo();
    }

    public void setCnpj(String cnpj) {
        if (cnpj != null) {
            // Remove tudo que não for número antes de atribuir ao campo
            this.cnpj = cnpj.replaceAll("[^0-9]", "");
        } else {
            this.cnpj = null;
        }
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public int getPrazoPagamentoDias() {
        return prazoPagamentoDias;
    }

    public void setPrazoPagamentoDias(int prazoPagamentoDias) {
        this.prazoPagamentoDias = prazoPagamentoDias;
    }

    public List<PlanoSaude> getPlanos() {
        return planos;
    }

    public void setPlanos(List<PlanoSaude> planos) {
        this.planos = planos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Convenio convenio)) {
            return false;
        }
        return id != null && id.equals(convenio.getId());
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

}
