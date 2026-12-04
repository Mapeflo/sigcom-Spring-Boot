package com.sigcom.exception;

import org.springframework.http.HttpStatus;

public class RecursoDuplicadoException extends SigcomException {

    public RecursoDuplicadoException(String mensaje) {
        super(HttpStatus.CONFLICT, CodigoError.CONFLICTO_DATOS, mensaje);
    }
}
