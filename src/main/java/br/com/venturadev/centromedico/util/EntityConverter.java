/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.util;



import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

@FacesConverter(value = "entityConverter")
public class EntityConverter implements Converter<Object> {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return this.getAttributesFrom(component).get(value);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null || value.equals("")) {
            return "";
        }

        String id = String.valueOf(this.getEntityId(value));
        if (id != null) {
            this.addAttribute(component, id, value);
            return id;
        }

        return (String) value;
    }

    private void addAttribute(UIComponent component, String key, Object value) {
        this.getAttributesFrom(component).put(key, value);
    }

    private Map<String, Object> getAttributesFrom(UIComponent component) {
        return component.getAttributes();
    }

    private Object getEntityId(Object entity) {
        try {
            // Tenta encontrar o campo anotado com @Id via reflexão
            return entity.getClass().getMethod("getId").invoke(entity);
        } catch (IllegalAccessException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            return null;
        }
    }
}