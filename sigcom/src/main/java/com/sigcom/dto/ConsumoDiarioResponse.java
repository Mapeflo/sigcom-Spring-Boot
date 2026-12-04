package com.sigcom.dto;

import com.sigcom.enums.NivelRiesgo;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class ConsumoDiarioResponse {
    private Long id;
    private Long ninoId;
    private String nombreNino;
    private String nombreMenu;
    private LocalDate fechaConsumo;
    private int frecuencia;
    private NivelRiesgo nivelRiesgo;
    private boolean autorizado;
    private List<String> alergenosDetectados;
}