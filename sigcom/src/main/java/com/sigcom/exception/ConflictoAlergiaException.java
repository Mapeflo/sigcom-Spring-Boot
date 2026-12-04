package com.sigcom.exception;

public class ConflictoAlergiaException extends ReglaNegocioException {

    public ConflictoAlergiaException(String mensaje) {
        super(CodigoError.ALERGENO_DETECTADO, mensaje);
    }
}
