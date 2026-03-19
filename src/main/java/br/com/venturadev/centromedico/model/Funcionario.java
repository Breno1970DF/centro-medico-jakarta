/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "funcionarios")
@Inheritance(strategy = InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name = "id_pessoa")
public class Funcionario extends Pessoa implements Serializable {

    @Column(nullable = false, unique = true, length = 20)
    private String matricula;

    @Column(name = "data_admissao", nullable = false)
    private LocalDate dataAdmissao;

    @Column(precision = 10, scale = 2)
    private BigDecimal salario;

    public Funcionario() {
        super();
    }

    // --- Métodos de Negócio ---
    /**
     * Registra o ponto eletrônico do funcionário. Em um sistema real, isso
     * alimentaria uma tabela de 'RegistroPonto'.
     */
    public String baterPonto() {
        LocalDateTime agora = LocalDateTime.now();
        // Lógica para salvar no banco de dados o log de entrada/saída
        return "Ponto registrado em: " + agora.toString() + " para a matrícula: " + this.matricula;
    }

    // --- Getters e Setters ---
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(LocalDate dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }
    
}
