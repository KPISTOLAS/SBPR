package com.example.demo.product.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class ReferenceNotFoundException extends ResponseStatusException {

    public ReferenceNotFoundException(String type, Long id) {
        super(HttpStatus.BAD_REQUEST, "Referenced " + type + " with id " + id + " was not found");
    }
}

