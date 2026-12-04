package com.sigcom.exception;

import org.springframework.http.HttpStatus;

public class ReglaNegocioException extends SigcomException {

    public ReglaNegocioException(String mensaje) {
        super(HttpStatus.UNPROCESSABLE_CONTENT, CodigoError.REGLA_NEGOCIO, mensaje);
    }

    protected ReglaNegocioException(CodigoError codigo, String mensaje) {
        super(HttpStatus.UNPROCESSABLE_CONTENT, codigo, mensaje);
    }
}
