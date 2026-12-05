package com.sigcom.dto;

import com.sigcom.enums.TipoComida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MenuRequest {
    @NotBlank(message = "El nombre del menú es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El tipo de comida es obligatorio")
    private TipoComida tipoComida;

    private boolean esEspecialAlergia;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    private BigDecimal precio;
    private List<Long> ingredientesIds;
}