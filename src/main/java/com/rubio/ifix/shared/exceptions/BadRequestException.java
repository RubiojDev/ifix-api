package com.rubio.ifix.shared.exceptions;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String resource) {
        super(resource + " no puede ser null");
    }

    public BadRequestException(String message, Long id) {
        super(message + " " + id);
    }
}
