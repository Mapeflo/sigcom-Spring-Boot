package com.sigcom.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ConsumoDiarioRequest {
    @NotNull(message = "El id de la ficha de salud es obligatorio")
    private Long fichaSaludId;

    @NotNull(message = "El id del menú es obligatorio")
    private Long menuId;

    @PastOrPresent(message = "La fecha de consumo no puede ser futura")
    private LocalDate fechaConsumo;

    @Min(value = 1, message = "La frecuencia debe ser al menos 1")
    private int frecuencia = 1;
}