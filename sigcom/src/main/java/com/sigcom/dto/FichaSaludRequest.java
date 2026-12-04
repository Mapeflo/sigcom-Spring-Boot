package com.sigcom.dto;

import lombok.Data;
import java.util.List;

@Data
public class FichaSaludRequest {
    private Long ninoId;
    private List<Long> ingredientesProhibidosIds;
}