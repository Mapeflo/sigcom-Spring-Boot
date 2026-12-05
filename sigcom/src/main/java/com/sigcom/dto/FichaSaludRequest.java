package com.sigcom.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class FichaSaludRequest {
    @NotNull(message = "El id del niño es obligatorio")
    private Long ninoId;
    private List<Long> ingredientesProhibidosIds;
}