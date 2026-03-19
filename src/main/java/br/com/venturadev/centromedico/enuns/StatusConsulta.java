/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.enuns;

public enum StatusConsulta {
    AGENDADA("Agendada", "info"),
    EM_ANDAMENTO("Em Atendimento", "warning"),
    REALIZADA("Realizada", "success"),
    CANCELADA("Cancelada", "danger"),
    NAO_COMPARECEU("Falta (No-show)", "secondary");

    private final String rotulo;
    private final String styleClass; // Útil para o componente p:badge do PrimeFaces

    StatusConsulta(String rotulo, String styleClass) {
        this.rotulo = rotulo;
        this.styleClass = styleClass;
    }

    public String getRotulo() {
        return rotulo;
    }

    public String getStyleClass() {
        return styleClass;
    }
}
