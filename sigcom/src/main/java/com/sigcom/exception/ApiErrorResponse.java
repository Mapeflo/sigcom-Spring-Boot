package com.sigcom.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.OffsetDateTime;
import java.util.List;

public record ApiErrorResponse(
        OffsetDateTime timestamp,
        int status,
        String error,
        CodigoError codigo,
        String mensaje,
        String ruta,
        @JsonInclude(JsonInclude.Include.NON_EMPTY)
        List<ErrorCampo> errores
) {
}
