package com.sigcom.exception;

import org.springframework.http.HttpStatus;

public abstract class SigcomException extends RuntimeException {

    private final HttpStatus status;
    private final CodigoError codigo;

    protected SigcomException(HttpStatus status, CodigoError codigo, String mensaje) {
        super(mensaje);
        this.status = status;
        this.codigo = codigo;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public CodigoError getCodigo() {
        return codigo;
    }
}
