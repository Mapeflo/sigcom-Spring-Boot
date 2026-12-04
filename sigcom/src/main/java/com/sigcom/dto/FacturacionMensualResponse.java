package com.sigcom.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class FacturacionMensualResponse {
    private Long ninoId;
    private String nombreNino;
    private int mes;
    private int anio;
    private BigDecimal costoFijoMensual;
    private int cantidadMenusOrdinarios;
    private BigDecimal costoMenusOrdinarios;
    private int cantidadMenusEspeciales;
    private BigDecimal costoMenusEspeciales;
    private BigDecimal totalComidas;
    private BigDecimal totalPagar;
}