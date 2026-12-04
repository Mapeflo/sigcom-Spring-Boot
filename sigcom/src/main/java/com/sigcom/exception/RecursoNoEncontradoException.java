package com.sigcom.exception;

import org.springframework.http.HttpStatus;

public class RecursoNoEncontradoException extends SigcomException {

    public RecursoNoEncontradoException(String mensaje) {
        super(HttpStatus.NOT_FOUND, CodigoError.RECURSO_NO_ENCONTRADO, mensaje);
    }

    public RecursoNoEncontradoException(String recurso, Object id) {
        super(HttpStatus.NOT_FOUND, CodigoError.RECURSO_NO_ENCONTRADO,
                recurso + " no encontrado con id: " + id);
    }
}
