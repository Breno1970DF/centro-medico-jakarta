/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.enuns;

public enum TipoSala {
    CONSULTORIO("Consultório Médico", "pi pi-user-edit"),
    TRIAGEM("Sala de Triagem", "pi pi-heart-fill"),
    CENTRO_CIRURGICO("Centro Cirúrgico", "pi pi-shield"),
    LEITO_INTERNACAO("Leito de Internação", "pi pi-tablet"),
    SALA_EXAME("Sala de Exames", "pi pi-search-plus"),
    RECEPCAO("Recepção/Espera", "pi pi-users");

    private final String rotulo;
    private final String icone; // Classe de ícone do PrimeIcons

    TipoSala(String rotulo, String icone) {
        this.rotulo = rotulo;
        this.icone = icone;
    }

    public String getRotulo() {
        return rotulo;
    }

    public String getIcone() {
        return icone;
    }
}
