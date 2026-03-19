/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.io.Serializable;

@Entity
@Table(name = "tipos_exames")
public class TipoExame implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do exame é obrigatório")
    @Column(nullable = false, unique = true)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String instrucoesPreparacao; // Ex: Jejum de 12 horas

    @Positive(message = "O valor base deve ser maior que zero")
    @Column(name = "valor_base", nullable = false)
    private Double valorBase = 0.01; // Inicialize com um valor mínimo positivo

    @NotNull(message = "O status deve ser definido")
    @Column(nullable = false)
    private Boolean ativo = true; // Em produção, exames novos costumam nascer ativos

    public TipoExame() {
    }

    // --- Métodos de Negócio ---
    /**
     * Define o nível de prioridade para o sistema de agendamento de exames.
     *
     * @return
     */
    public String getNivelPrioridade() {
        return Boolean.TRUE.equals(ativo) ? "ALTA (STAT)" : "NORMAL (ELETIVO)";
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getInstrucoesPreparacao() {
        return instrucoesPreparacao;
    }

    public void setInstrucoesPreparacao(String instrucoesPreparacao) {
        this.instrucoesPreparacao = instrucoesPreparacao;
    }

    public Double getValorBase() {
        return valorBase;
    }

    public void setValorBase(Double valorBase) {
        this.valorBase = valorBase;
    }

    

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TipoExame that = (TipoExame) o;
    return id != null && id.equals(that.id);
}

@Override
public int hashCode() {
    return id != null ? id.hashCode() : 0;
}
}
