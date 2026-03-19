/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.enuns;

public enum StatusEquipamento {
    OPERACIONAL("Operacional", "success"),
    EM_MANUTENCAO("Em Manutenção", "warning"),
    FORA_DE_USO("Fora de Uso", "danger"),
    AGUARDANDO_CALIBRACAO("Aguardando Calibração", "info");

    private final String label;
    private final String severity;

    StatusEquipamento(String label, String severity) {
        this.label = label;
        this.severity = severity;
    }

    public String getLabel() {
        return label;
    }

    public String getSeverity() {
        return severity;
    }
}
