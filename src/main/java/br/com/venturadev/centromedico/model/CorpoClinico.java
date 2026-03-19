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
@Table(name = "corpo_clinico")
@Inheritance(strategy = InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name = "id_pessoa") // Vincula ao ID da tabela Funcionario/Pessoa
public abstract class CorpoClinico extends Funcionario implements Serializable {

    @Column(name = "registro_profissional", nullable = false, unique = true, length = 30)
    private String registroProfissional;

    // Armazenamento de especialidades como uma tabela de apoio simples
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "especialidades_clinicas",
            joinColumns = @JoinColumn(name = "id_corpo_clinico"))
    @Column(name = "nome_especialidade")
    private List<String> especialidades = new ArrayList<>();

    public CorpoClinico() {
        super();
    }

    // --- Getters e Setters ---
    public String getRegistroProfissional() {
        return registroProfissional;
    }

    public void setRegistroProfissional(String registroProfissional) {
        this.registroProfissional = registroProfissional;
    }

    public List<String> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<String> especialidades) {
        this.especialidades = especialidades;
    }
}
