/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

@Entity
@Table(name = "planos_saude")
public class PlanoSaude implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do plano (ex: Ouro, Prata) é obrigatório")
    @Column(name = "nome_plano", nullable = false)
    private String nomePlano;

    @NotBlank(message = "O tipo de cobertura deve ser especificado")
    @Column(name = "tipo_cobertura")
    private String tipoCobertura; // Ex: Nacional, Regional, Ambulatorial

    @DecimalMin(value = "0.0", message = "A tabela de preço não pode ser negativa")
    @Column(name = "tabela_preco")
    private float tabelaPreco;

    @Column(nullable = false)
    private boolean ativo = true;

    // Relacionamento com o Convênio (Muitos Planos para Um Convênio)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_convenio", nullable = false)
    private Convenio convenio;

    public PlanoSaude() {
    }

    // --- Métodos de Negócio ---
    /**
     * Calcula o valor de um procedimento aplicando o fator multiplicador do
     * plano.
     */
    public float calcularValorProcedimento(float valorBase) {
        // Exemplo: O preço final é o valor base do procedimento * multiplicador da tabela
        return valorBase * (tabelaPreco / 100);
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomePlano() {
        return nomePlano;
    }

    public void setNomePlano(String nomePlano) {
        this.nomePlano = nomePlano;
    }

    public String getTipoCobertura() {
        return tipoCobertura;
    }

    public void setTipoCobertura(String tipoCobertura) {
        this.tipoCobertura = tipoCobertura;
    }

    public float getTabelaPreco() {
        return tabelaPreco;
    }

    public void setTabelaPreco(float tabelaPreco) {
        this.tabelaPreco = tabelaPreco;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Convenio getConvenio() {
        return convenio;
    }

    public void setConvenio(Convenio convenio) {
        this.convenio = convenio;
    }
    
}
