/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "recepcionistas")
@PrimaryKeyJoinColumn(name = "id_pessoa")
public class Recepcionista extends Administrativo implements Serializable {

    public Recepcionista() {
        super();
    }

    // --- Métodos de Negócio (Orquestração via EJB/Service) ---
    /**
     * Cria um novo agendamento no sistema.
     *
     * @param paciente O paciente alvo.
     * @param medico O médico executor.
     * @param data O horário da consulta.
     * @return A nova instância de Consulta.
     */
    public Consulta agendarConsulta(Paciente paciente, Medico medico, LocalDateTime data) {
        Consulta novaConsulta = new Consulta();
        novaConsulta.setPaciente(paciente);
        novaConsulta.setMedico(medico);
        novaConsulta.setDataHora(data);
        // O status inicial é definido como AGENDADA no construtor da Consulta
        return novaConsulta;
    }

    /**
     * Instancia um novo paciente para ser persistido.
     */
    public Paciente cadastrarPaciente(String nome, String cpf) {
        Paciente novo = new Paciente();
        novo.setNome(nome);
        novo.setCpf(cpf);
        return novo;
    }
}
