package com.sigcom.dto;

import lombok.Data;

@Data
public class IngredienteResponse {
    private Long id;
    private String nombre;
    private boolean alergenoComun;
}