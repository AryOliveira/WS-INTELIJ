package com.devsuperior.azcommerce.dto;

public class FieldMessage {

    private String fieldname;
    private String message;

    public FieldMessage(String name, String message) {
        this.fieldname = name;
        this.message = message;
    }

    public String getName() {
        return fieldname;
    }

    public String getMessage() {
        return message;
    }
}
