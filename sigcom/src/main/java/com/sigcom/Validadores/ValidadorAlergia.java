package com.sigcom.Validadores;

import com.sigcom.enums.NivelRiesgo;
import com.sigcom.model.*;
import java.util.List;

public class ValidadorAlergia {

    public NivelRiesgo validarConsumo(ConsumoDiario consumo) {
        FichaSalud ficha = consumo.getFichaSalud();
        Menu menu = consumo.getMenu();

        List<Ingrediente> alergenosDetectados = obtenerAlergenosPresentes(ficha, menu);

        if (alergenosDetectados.isEmpty()) {
            consumo.setNivelRiesgo(NivelRiesgo.SANO);
            consumo.setAutorizado(true);
        } else {
            consumo.setNivelRiesgo(NivelRiesgo.  RIESGO_AL_ALERGIA);
            consumo.setAutorizado(false);
        }

        return consumo.getNivelRiesgo();
    }

    public List<Ingrediente> obtenerAlergenosPresentes(FichaSalud ficha, Menu menu) {
        if (ficha == null || ficha.getIngredientesProhibidos() == null || ficha.getIngredientesProhibidos().isEmpty()) {
            return List.of();
        }

        return menu.getIngredientes().stream()
                .filter(ingrediente -> ficha.getIngredientesProhibidos().contains(ingrediente))
                .toList();
    }

    public boolean requiereMenuEspecial(FichaSalud ficha) {
        return ficha != null
                && ficha.getIngredientesProhibidos() != null
                && !ficha.getIngredientesProhibidos().isEmpty();
    }
}