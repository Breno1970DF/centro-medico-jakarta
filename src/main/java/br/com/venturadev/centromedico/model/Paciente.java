/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pacientes")
@PrimaryKeyJoinColumn(name = "id_pessoa") // Vincula o ID à tabela Pessoa
public class Paciente extends Pessoa implements Serializable {

    @Column(name = "numero_carteirinha", length = 50)
    private String numeroCarteirinha;

    @Column(name = "validade_plano")
    private LocalDate validadePlano;

    // Mapeamento de lista de Strings (Alergias) em uma tabela auxiliar
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "paciente_alergias", joinColumns = @JoinColumn(name = "id_paciente"))
    @Column(name = "alergia")
    private List<String> alergias = new ArrayList<>();

    // Relacionamento com o Prontuário (Composição)
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    private Prontuario prontuario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_plano_saude")
    private PlanoSaude planoSaude;

    public Paciente() {
        super();
    }

    // --- Métodos de Negócio ---
    /**
     * Retorna o histórico de atendimentos do prontuário
     */
    public List<String> verHistorico() {
        if (this.prontuario != null) {
            return this.prontuario.getHistoricoCompleto();
        }
        return new ArrayList<>();
    }

    /**
     * Lógica para atualizar dados cadastrais ou status do plano
     */
    public void atualizarDados(String novoNumero, LocalDate novaValidade) {
        this.numeroCarteirinha = novoNumero;
        this.validadePlano = novaValidade;
        System.out.println("Dados do paciente " + this.getNome() + " atualizados.");
    }
    
    public PlanoSaude getPlanoSaude() {
        return planoSaude;
    }

    public void setPlanoSaude(PlanoSaude planoSaude) {
        this.planoSaude = planoSaude;
    }

    // --- Getters e Setters ---
    public String getNumeroCarteirinha() {
        return numeroCarteirinha;
    }

    public void setNumeroCarteirinha(String numeroCarteirinha) {
        this.numeroCarteirinha = numeroCarteirinha;
    }

    public LocalDate getValidadePlano() {
        return validadePlano;
    }

    public void setValidadePlano(LocalDate validadePlano) {
        this.validadePlano = validadePlano;
    }

    public List<String> getAlergias() {
        return alergias;
    }

    public void setAlergias(List<String> alergias) {
        this.alergias = alergias;
    }

    public Prontuario getProntuario() {
        return prontuario;
    }

    public void setProntuario(Prontuario prontuario) {
        this.prontuario = prontuario;
    }
    
    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Paciente paciente)) return false;
    return id != null && id.equals(paciente.getId());
}

@Override
public int hashCode() {
    return id != null ? id.hashCode() : 0;
}
}

