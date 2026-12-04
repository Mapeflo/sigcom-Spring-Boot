package com.sigcom.validation;

import com.sigcom.exception.ReglaNegocioException;

public final class ValidationUtils {

    private ValidationUtils() {
    }

    public static String normalizarTexto(String valor) {
        return valor == null ? null : valor.trim();
    }

    public static String normalizarDocumento(String documento) {
        return documento == null ? null : documento.trim().toUpperCase();
    }

    public static void exigirNoVacio(String valor, String mensajeError) {
        if (valor == null || valor.isBlank()) {
            throw new ReglaNegocioException(mensajeError);
        }
    }
}
