/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.validador;

import br.com.venturadev.centromedico.util.CNPJValidator;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("cnpjValidator")
public class CnpjFacesValidator implements Validator<String> {

    @Override
    public void validate(FacesContext context, UIComponent component, String value) throws ValidatorException {
        if (value == null || value.isEmpty()) {
            return;
        }

        // Instancia a lógica de validação (ou injeta se for managed=true)
        CNPJValidator validator = new CNPJValidator();
        
        if (!validator.isValid(value, null)) {
            FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                "CNPJ Inválido", "O número informado não é um CNPJ real.");
            throw new ValidatorException(msg);
        }
    }
}