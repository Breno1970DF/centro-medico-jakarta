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
@Table(name = "agendas", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"id_medico", "data_agenda"})
})
public class Agenda implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_agenda", nullable = false)
    private LocalDate data;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medico", nullable = false)
    private Medico medicoResponsavel;

    // Composição com os horários (slots) do dia
    @OneToMany(mappedBy = "agenda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SlotAgenda> slots = new ArrayList<>();

    public Agenda() {
    }

    // --- Métodos de Negócio ---
    /**
     * Bloqueia um horário específico (ex: para intervalo de almoço ou
     * congresso).
     *
     * @param slot O slot de horário a ser indisponibilizado.
     */
    public void bloquearHorario(SlotAgenda slot) {
        if (slots.contains(slot)) {
            slot.setDisponivel(false);
            slot.setMotivoBloqueio("Bloqueio Administrativo/Médico");
        }
    }

    /**
     * Método utilitário para gerar slots automáticos (ex: a cada 30 min)
     */
    public void gerarGradePadrao() {
        // Lógica para popular a lista 'slots' com horários comerciais
    }

    // --- Getters e Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Medico getMedicoResponsavel() {
        return medicoResponsavel;
    }

    public void setMedicoResponsavel(Medico medicoResponsavel) {
        this.medicoResponsavel = medicoResponsavel;
    }

    public List<SlotAgenda> getSlots() {
        return slots;
    }

    public void setSlots(List<SlotAgenda> slots) {
        this.slots = slots;
    }
    
}
