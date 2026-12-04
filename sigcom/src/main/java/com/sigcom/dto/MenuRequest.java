package com.sigcom.dto;

import com.sigcom.enums.TipoComida;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MenuRequest {
    private String nombre;
    private String descripcion;
    private TipoComida tipoComida;
    private boolean esEspecialAlergia;
    private BigDecimal precio;
    private List<Long> ingredientesIds;
}