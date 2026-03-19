/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "triagens")
public class Triagem implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_triagem", nullable = false)
    private LocalDateTime dataRegistro;

    // Sinais Vitais
    @Column(name = "pressao_arterial") // Ex: 12.8f
    private String pressaoArterial;

    @DecimalMin(value = "30.0", message = "Temperatura abaixo do normal")
    private float temperatura;

    private float peso;
    private float altura;

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    // Relacionamento com quem realizou (Enfermeiro)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_enfermeiro", nullable = false)
    private Enfermeiro enfermeiroResponsavel;

    // Relacionamento 1:1 com a Consulta
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_consulta", nullable = false, unique = true)
    private Consulta consulta;

    public Triagem() {
        this.dataRegistro = LocalDateTime.now();
    }

    // --- Métodos de Negócio ---

    /**
     * Calcula o IMC (Índice de Massa Corporal) do paciente no momento da triagem.
     * IMC = peso / (altura * altura)
     */
    public float calcularIMC() {
        if (altura > 0) {
            return peso / (altura * altura);
        }
        return 0;
    }

    // --- Getters e Setters ---
    // (Omitidos para brevidade)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(LocalDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public String getPressaoArterial() {
        return pressaoArterial;
    }

    public void setPressaoArterial(String pressaoArterial) {
        this.pressaoArterial = pressaoArterial;
    }

   
    public float getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Enfermeiro getEnfermeiroResponsavel() {
        return enfermeiroResponsavel;
    }

    public void setEnfermeiroResponsavel(Enfermeiro enfermeiroResponsavel) {
        this.enfermeiroResponsavel = enfermeiroResponsavel;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }
    
    
}