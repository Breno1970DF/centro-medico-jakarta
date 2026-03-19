/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medicos")
@PrimaryKeyJoinColumn(name = "id_corpo_clinico") // Chave estrangeira para a tabela Pessoa
public class Medico extends Funcionario implements Serializable {

    @Column(nullable = false, unique = true, length = 20)
    private String crm;

    @ElementCollection(fetch = FetchType.EAGER) // Garante que a lista venha preenchida
    @CollectionTable(name = "especialidades_corpo_clinico",
            joinColumns = @JoinColumn(name = "id_profissional"))
    @Column(name = "especialidade")
    private List<String> especialidades = new ArrayList<>();

    // Relacionamento com as consultas que o médico realiza
    @OneToMany(mappedBy = "medico", fetch = FetchType.LAZY)
    private List<Consulta> consultas;

    public Medico() {
        super();
    }

    // --- Métodos de Negócio (Lógica Clínica) ---
    /**
     * Gera uma nova prescrição vinculada a um prontuário
     */
    public void prescreverMedicamento(Prontuario prontuario, String medicamentos, String posologia) {
        // Lógica para instanciar uma Prescricao e adicionar ao Prontuario
        System.out.println("Médico " + this.getNome() + " prescrevendo: " + medicamentos);
    }

    /**
     * Cria uma solicitação de exames laboratoriais ou de imagem
     */
    public void solicitarExames(Paciente paciente, List<String> listaExames) {
        // Lógica para gerar PedidoExame
    }

    /**
     * Emite um laudo oficial para um exame ou consulta realizada
     */
    public String emitirLaudo(String diagnostico, String observacoes) {
        StringBuilder laudo = new StringBuilder();
        laudo.append("LAUDO MÉDICO - CRM: ").append(this.crm).append("\n");
        laudo.append("Diagnóstico: ").append(diagnostico).append("\n");
        laudo.append("Obs: ").append(observacoes);
        return laudo.toString();
    }

    // --- Getters e Setters ---
    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }


    public List<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }

    public List<String> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<String> especialidades) {
        this.especialidades = especialidades;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Medico medico)) {
            return false;
        }
        return id != null && id.equals(medico.getId());
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
