/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prontuarios")
public class Prontuario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    // Relacionamento 1:1 com Paciente
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false, unique = true)
    private Paciente paciente;

    // Composição 1:N com RegistroClinico (Evoluções, Prescrições, Exames)
    @OneToMany(mappedBy = "prontuario", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dataRegistro DESC") // O JPA já traz a lista ordenada do mais recente para o mais antigo
    private List<RegistroClinico> registros = new ArrayList<>();

    public Prontuario() {
        // Define a data de criação automaticamente na instância
        this.dataCriacao = LocalDateTime.now();
    }

    // --- Métodos de Negócio ---
    /**
     * Retorna o histórico completo formatado de todos os registros clínicos.
     * @return 
     */
    public List<String> getHistoricoCompleto() {
        List<String> historico = new ArrayList<>();

        if (registros == null || registros.isEmpty()) {
            historico.add("Nenhum registro clínico encontrado para este paciente.");
            return historico;
        }

        for (RegistroClinico registro : registros) {
            // Supondo que RegistroClinico tenha os métodos getAutor() e getDescricao()
            String entrada = String.format("[%s] %s (Dr. %s): %s",
                    registro.getDataRegistro().toString(),
                    registro.getClass().getSimpleName(), // Ex: "Prescricao", "Diagnostico"
                    registro.getAutor() != null ? registro.getAutor().getNome() : "Desconhecido",
                    registro.getDescricao()
            );
            historico.add(entrada);
        }

        return historico;
    }

    /**
     * Método utilitário para adicionar um novo registro garantindo o vínculo
     * bidirecional
     * @param registro
     */
    public void adicionarRegistro(RegistroClinico registro) {
        this.registros.add(registro);
        registro.setProntuario(this); // Mantém a integridade do objeto em memória
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public List<RegistroClinico> getRegistros() {
        return registros;
    }

    public void setRegistros(List<RegistroClinico> registros) {
        this.registros = registros;
    }
}
