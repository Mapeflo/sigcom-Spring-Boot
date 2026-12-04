package com.sigcom.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ConsumoDiarioRequest {
    private Long fichaSaludId;
    private Long menuId;
    private LocalDate fechaConsumo;
    private int frecuencia = 1;
}