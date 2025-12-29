package com.rubio.ifix.shared.exceptions;

public class ResourceAlreadyExistsException extends RuntimeException {
    public ResourceAlreadyExistsException(String resource, String name) {
        super(resource + " ya existe: " + name);
    }
}
