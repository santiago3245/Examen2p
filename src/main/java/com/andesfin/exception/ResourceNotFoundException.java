package com.andesfin.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
    }

    public ResourceNotFoundException(String recurso, String id) {
        super(String.format("%s no encontrado con id: %s", recurso, id));
    }
}
