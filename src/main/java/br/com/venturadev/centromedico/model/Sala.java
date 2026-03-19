/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import br.com.venturadev.centromedico.enuns.TipoSala;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "salas")
public class Sala implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O número da sala é obrigatório")
    @Column(nullable = false, unique = true, length = 10)
    private String numero;

    @NotNull(message = "O tipo da sala deve ser definido")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_sala", nullable = false)
    private TipoSala tipo;

    @Min(value = 1, message = "A capacidade mínima é de 1 pessoa")
    @Column(nullable = false)
    private int capacidade = 1;

    @Column(nullable = false)
    private Boolean disponivel = true;
    
    @Enumerated(EnumType.STRING)
    private TipoSala statusSala;

    // Relacionamento com equipamentos alocados na sala
    @OneToMany(mappedBy = "sala", cascade = CascadeType.ALL)
    private List<Equipamento> equipamentos;

    public Sala() {
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public TipoSala getTipo() {
        return tipo;
    }

    public void setTipo(TipoSala tipo) {
        this.tipo = tipo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }

    public List<Equipamento> getEquipamentos() {
        return equipamentos;
    }

    public void setEquipamentos(List<Equipamento> equipamentos) {
        this.equipamentos = equipamentos;
    }

    public TipoSala getStatusSala() {
        return statusSala;
    }

    public void setStatusSala(TipoSala statusSala) {
        this.statusSala = statusSala;
    }
    
}
