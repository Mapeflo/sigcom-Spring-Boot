package com.sigcom.dto;

import lombok.Data;
import java.util.List;

@Data
public class FichaSaludResponse {
    private Long id;
    private Long ninoId;
    private String nombreNino;
    private boolean requiereMenuEspecial;
    private List<IngredienteResponse> ingredientesProhibidos;
}