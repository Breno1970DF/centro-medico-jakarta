/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.converter;


import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.inject.Named;

@Named // Permite que seja encontrado pelo nome "genericEntityConverter"
@FacesConverter(value = "entityConverter", managed = true)
public class GenericEntityConverter implements Converter<Object> {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty() || value.equals("null")) {
            return null;
        }

        try {
            // Recupera a classe do atributo alvo via reflexão do componente
            Class<?> entityClass = component.getValueExpression("value").getType(context.getELContext());
            return em.find(entityClass, Long.valueOf(value));
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return "";
        }

        try {
            // Extrai o ID do objeto (assume-se que todas as suas entidades têm um método getId())
            Object id = value.getClass().getMethod("getId").invoke(value);
            return (id != null) ? id.toString() : "";
        } catch (Exception e) {
            return "";
        }
    }
}