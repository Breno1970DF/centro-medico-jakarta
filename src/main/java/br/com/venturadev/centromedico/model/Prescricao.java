/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prescricoes")
@PrimaryKeyJoinColumn(name = "id_registro")
public class Prescricao extends RegistroClinico implements Serializable {

    @NotBlank(message = "A posologia é obrigatória para a segurança do paciente")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String posologia;

    // Relacionamento N:N com Medicamentos
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "prescricao_medicamentos",
            joinColumns = @JoinColumn(name = "id_prescricao"),
            inverseJoinColumns = @JoinColumn(name = "id_medicamento")
    )
    private List<Medicamento> medicamentos = new ArrayList<>();

    public Prescricao() {
        super();
    }

    // --- Métodos de Negócio ---
    /**
     * Valida se existem medicamentos na prescrição que podem reagir
     * negativamente.
     *
     * @return true se a prescrição for segura, false se houver risco detectado.
     */
    public boolean validarInteracaoMedicamentosa() {
        if (medicamentos == null || medicamentos.size() < 2) {
            return true; // Sem risco com apenas um ou nenhum medicamento
        }

        // Lógica: No mundo real, isso consultaria uma base de dados farmacológica.
        // Aqui, exemplificamos a estrutura de validação.
        return medicamentos.stream()
                .noneMatch(m -> m.getPrincipioAtivo().equalsIgnoreCase("Incompatível"));
    }

    // --- Getters e Setters ---
    public String getPosologia() {
        return posologia;
    }

    public void setPosologia(String posologia) {
        this.posologia = posologia;
    }

    public List<Medicamento> getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(List<Medicamento> medicamentos) {
        this.medicamentos = medicamentos;
    }
}
