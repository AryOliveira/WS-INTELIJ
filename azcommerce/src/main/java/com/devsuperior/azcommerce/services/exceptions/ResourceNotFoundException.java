package com.devsuperior.azcommerce.services.exceptions;

public class ResourceNotFoundException extends RuntimeException {

    public  ResourceNotFoundException (String msg) {
        super(msg);
    }

}
