/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;


import br.com.venturadev.centromedico.enuns.StatusEquipamento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

import java.time.LocalDate;

@Entity
@Table(name = "equipamentos")
public class Equipamento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nomeEquipamento;
    
    @NotBlank(message = "O número de patrimônio é obrigatório")
    @Column(nullable = false, unique = true, length = 50)
    private String patrimonio;

    @Column(name = "ultima_manutencao")
    private LocalDate ultimaManutencao;

    @NotNull(message = "O status do equipamento é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEquipamento status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sala")
    private Sala sala;

    public Equipamento() {
        this.status = StatusEquipamento.OPERACIONAL;
    }

    // --- Métodos de Negócio ---
    /**
     * Verifica se o equipamento precisa de manutenção (ex: mais de 365 dias)
     */
    public boolean precisaManutencao() {
        if (ultimaManutencao == null) {
            return true;
        }
        return ultimaManutencao.plusYears(1).isBefore(LocalDate.now());
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public LocalDate getUltimaManutencao() {
        return ultimaManutencao;
    }

    public void setUltimaManutencao(LocalDate ultimaManutencao) {
        this.ultimaManutencao = ultimaManutencao;
    }

    public StatusEquipamento getStatus() {
        return status;
    }

    public void setStatus(StatusEquipamento status) {
        this.status = status;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public String getNomeEquipamento() {
        return nomeEquipamento;
    }

    public void setNomeEquipamento(String nomeEquipamento) {
        this.nomeEquipamento = nomeEquipamento;
    }
    
}
