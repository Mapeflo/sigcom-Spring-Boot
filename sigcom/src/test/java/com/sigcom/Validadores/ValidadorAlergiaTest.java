package com.sigcom.Validadores;

import com.sigcom.enums.NivelRiesgo;
import com.sigcom.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidadorAlergiaTest {

    private ValidadorAlergia validadorAlergia;
    private Ingrediente mani;
    private Ingrediente pollo;
    private FichaSalud fichaConAlergia;
    private FichaSalud fichaSinAlergia;

    @BeforeEach
    void setUp() {
        validadorAlergia = new ValidadorAlergia();

        mani = new Ingrediente();
        mani.setId(1L);
        mani.setNombre("Maní");
        mani.setAlergenoComun(true);

        pollo = new Ingrediente();
        pollo.setId(2L);
        pollo.setNombre("Pollo");
        pollo.setAlergenoComun(false);

        fichaConAlergia = new FichaSalud();
        fichaConAlergia.setId(1L);
        fichaConAlergia.setIngredientesProhibidos(List.of(mani));

        fichaSinAlergia = new FichaSalud();
        fichaSinAlergia.setId(2L);
        fichaSinAlergia.setIngredientesProhibidos(List.of());
    }

    @Test
    void validarConsumo_CuandoHayAlergeno_DebeMarcarRiesgoYNoAutorizar() {
        Menu menuConMani = new Menu();
        menuConMani.setNombre("Galletas de Maní");
        menuConMani.setIngredientes(List.of(mani));

        ConsumoDiario consumo = new ConsumoDiario();
        consumo.setFichaSalud(fichaConAlergia);
        consumo.setMenu(menuConMani);

        NivelRiesgo resultado = validadorAlergia.validarConsumo(consumo);

        assertEquals(NivelRiesgo.RIESGO_AL_ALERGIA, resultado);
        assertFalse(consumo.isAutorizado());
    }

    @Test
    void validarConsumo_CuandoNoHayAlergeno_DebeMarcarSanoYAutorizar() {
        Menu menuSeguro = new Menu();
        menuSeguro.setNombre("Pollo a la plancha");
        menuSeguro.setIngredientes(List.of(pollo));

        ConsumoDiario consumo = new ConsumoDiario();
        consumo.setFichaSalud(fichaConAlergia);
        consumo.setMenu(menuSeguro);

        NivelRiesgo resultado = validadorAlergia.validarConsumo(consumo);

        assertEquals(NivelRiesgo.SANO, resultado);
        assertTrue(consumo.isAutorizado());
    }

    @Test
    void obtenerAlergenosPresentes_DebeRetornarSoloIngredientesProhibidosEnMenu() {
        Menu menuMixto = new Menu();
        menuMixto.setIngredientes(List.of(mani, pollo));

        List<Ingrediente> detectados = validadorAlergia.obtenerAlergenosPresentes(fichaConAlergia, menuMixto);

        assertEquals(1, detectados.size());
        assertEquals("Maní", detectados.get(0).getNombre());
    }

    @Test
    void requiereMenuEspecial_DebeDetectarCorrectamenteSiTieneAlergias() {
        assertTrue(validadorAlergia.requiereMenuEspecial(fichaConAlergia));
        assertFalse(validadorAlergia.requiereMenuEspecial(fichaSinAlergia));
    }
}