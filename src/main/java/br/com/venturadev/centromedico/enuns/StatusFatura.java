/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.enuns;

public enum StatusFatura {
    ABERTA("Aberta", "warning", true),
    PAGA("Paga", "success", false),
    VENCIDA("Vencida", "danger", true),
    GLOSADA("Glosada (Auditando)", "info", true),
    CANCELADA("Cancelada", "secondary", false);
    

    private final String rotulo;
    private final String styleClass;
    private final boolean podeEditar;

    StatusFatura(String rotulo, String styleClass, boolean podeEditar) {
        this.rotulo = rotulo;
        this.styleClass = styleClass;
        this.podeEditar = podeEditar;
    }

    public String getRotulo() {
        return rotulo;
    }

    public String getStyleClass() {
        return styleClass;
    }

    public boolean isPodeEditar() {
        return podeEditar;
    }
}
