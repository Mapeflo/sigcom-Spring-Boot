package com.sigcom.exception;

public class RecogidaNoAutorizadaException extends ReglaNegocioException {

    public RecogidaNoAutorizadaException(String mensaje) {
        super(CodigoError.RECOGIDA_NO_AUTORIZADA, mensaje);
    }
}
