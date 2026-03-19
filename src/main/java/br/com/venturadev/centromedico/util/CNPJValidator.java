/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.util;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CNPJValidator implements ConstraintValidator<CNPJ, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) return true;

        String cnpj = value.replaceAll("[^0-9]", "");
        if (cnpj.length() != 14 || cnpj.matches("(\\d)\\1{14}")) return false;

        try {
            return calcularDigito(cnpj.substring(0, 12)).equals(cnpj.substring(12, 14));
        } catch (Exception e) {
            return false;
        }
    }

    private String calcularDigito(String base) {
        int[] peso1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] peso2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        int d1 = somar(base, peso1);
        d1 = 11 - (d1 % 11);
        if (d1 >= 10) d1 = 0;

        int d2 = somar(base + d1, peso2);
        d2 = 11 - (d2 % 11);
        if (d2 >= 10) d2 = 0;

        return "" + d1 + d2;
    }

    private int somar(String str, int[] peso) {
        int soma = 0;
        for (int i = 0; i < str.length(); i++) {
            soma += Integer.parseInt(str.substring(i, i + 1)) * peso[i];
        }
        return soma;
    }
}