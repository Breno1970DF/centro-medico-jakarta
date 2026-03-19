/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

@Entity
@Table(name = "itens_fatura")
public class ItemFatura implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A descrição do item é necessária para a nota fiscal")
    @Column(nullable = false)
    private String descricao;

    @Column(name = "valor_unitario", nullable = false)
    private float valorUnitario;

    @Min(value = 1, message = "A quantidade mínima é 1")
    private int quantidade = 1;

    @Column(name = "valor_total", nullable = false)
    private float valorTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_fatura", nullable = false)
    private Fatura fatura;

    public ItemFatura() {
    }

    // --- Gatilhos de Ciclo de Vida (Lógica de Cálculo) ---
    @PrePersist
    @PreUpdate
    public void calcularTotal() {
        this.valorTotal = this.valorUnitario * this.quantidade;
    }

    /**
     * Retorna o preço de uma única unidade deste item. Este método é utilizado
     * pelo motor de cálculo da Fatura para somar os totais.
     *
     * @return O valor unitário do procedimento, medicamento ou material.
     */
    public float getPrecoUnitario() {
        return this.valorUnitario;
    }

    public void setPrecoUnitario(float precoUnitario) {
        this.valorUnitario = precoUnitario;
    }

    // O valor total do item é derivado: getPrecoUnitario() * quantidade
    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public float getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(float valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }
}
