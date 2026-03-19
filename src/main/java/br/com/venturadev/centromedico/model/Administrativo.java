/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "administrativos")
@PrimaryKeyJoinColumn(name = "id_pessoa")
public class Administrativo extends Funcionario implements Serializable {

    @Column(nullable = false, length = 50)
    private String departamento;

    public Administrativo() {
        super();
    }

    // --- Métodos de Negócio ---
    /**
     * Gera um relatório gerencial baseado no tipo solicitado. No Jakarta EE,
     * isso costuma acionar um serviço de JasperReports ou PDFBox.
     */
    public String gerarRelatorio(String tipoRelatorio) {
        // Lógica para disparar a geração de indicadores (KPIs)
        return "Relatório de " + tipoRelatorio + " gerado com sucesso pelo depto: " + this.departamento;
    }

    // --- Getters e Setters ---
    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}
