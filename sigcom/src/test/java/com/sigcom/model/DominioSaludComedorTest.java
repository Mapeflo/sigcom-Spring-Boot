package com.sigcom.model;

import com.sigcom.enums.NivelRiesgo;
import com.sigcom.enums.TipoComida;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DominioSaludComedorTest {

    @Test
    void ingrediente_DebeAsignarYRetornarPropiedadesCorrectamente() {
        Ingrediente ingrediente = new Ingrediente();
        ingrediente.setId(1L);
        ingrediente.setNombre("Leche entera");
        ingrediente.setAlergenoComun(true);

        assertEquals(1L, ingrediente.getId());
        assertEquals("Leche entera", ingrediente.getNombre());
        assertTrue(ingrediente.isAlergenoComun());
    }

    @Test
    void fichaSalud_DebeAsociarNinoYListaDeAlergias() {
        Nino nino = new Nino();
        nino.setId(10L);
        nino.setNombreCompleto("Lucas Martínez");

        Ingrediente gluten = new Ingrediente();
        gluten.setId(2L);
        gluten.setNombre("Gluten");
        gluten.setAlergenoComun(true);

        FichaSalud ficha = new FichaSalud();
        ficha.setId(1L);
        ficha.setNino(nino);
        ficha.setIngredientesProhibidos(List.of(gluten));

        assertEquals(1L, ficha.getId());
        assertEquals("Lucas Martínez", ficha.getNino().getNombreCompleto());
        assertEquals(1, ficha.getIngredientesProhibidos().size());
        assertEquals("Gluten", ficha.getIngredientesProhibidos().get(0).getNombre());
    }

    @Test
    void fichaSalud_DebeInicializarListaProhibidosVaciaPorDefecto() {
        FichaSalud ficha = new FichaSalud();
        assertNotNull(ficha.getIngredientesProhibidos());
        assertTrue(ficha.getIngredientesProhibidos().isEmpty());
    }

    @Test
    void menu_DebeConfigurarTipoComidaPrecioEIngredientes() {
        Ingrediente pollo = new Ingrediente();
        pollo.setId(3L);
        pollo.setNombre("Pechuga de pollo");

        Menu menu = new Menu();
        menu.setId(5L);
        menu.setNombre("Almuerzo Especial Pollo");
        menu.setDescripcion("Sin lácteos ni gluten");
        menu.setTipoComida(TipoComida.ALMUERZO);
        menu.setEsEspecialAlergia(true);
        menu.setPrecio(new BigDecimal("14500"));
        menu.setIngredientes(List.of(pollo));

        assertEquals(5L, menu.getId());
        assertEquals("Almuerzo Especial Pollo", menu.getNombre());
        assertEquals("Sin lácteos ni gluten", menu.getDescripcion());
        assertEquals(TipoComida.ALMUERZO, menu.getTipoComida());
        assertTrue(menu.isEsEspecialAlergia());
        assertEquals(new BigDecimal("14500"), menu.getPrecio());
        assertEquals(1, menu.getIngredientes().size());
    }

    @Test
    void consumoDiario_DebeConfigurarFrecuenciaPorDefectoYEstados() {
        ConsumoDiario consumoDefecto = new ConsumoDiario();
        assertEquals(1, consumoDefecto.getFrecuencia());

        FichaSalud ficha = new FichaSalud();
        ficha.setId(1L);

        Menu menu = new Menu();
        menu.setId(2L);

        LocalDate hoy = LocalDate.of(2026, 12, 4);

        ConsumoDiario consumo = new ConsumoDiario();
        consumo.setId(20L);
        consumo.setFichaSalud(ficha);
        consumo.setMenu(menu);
        consumo.setFechaConsumo(hoy);
        consumo.setFrecuencia(2);
        consumo.setNivelRiesgo(NivelRiesgo.SANO);
        consumo.setAutorizado(true);

        assertEquals(20L, consumo.getId());
        assertEquals(1L, consumo.getFichaSalud().getId());
        assertEquals(2L, consumo.getMenu().getId());
        assertEquals(hoy, consumo.getFechaConsumo());
        assertEquals(2, consumo.getFrecuencia());
        assertEquals(NivelRiesgo.SANO, consumo.getNivelRiesgo());
        assertTrue(consumo.isAutorizado());
    }

    @Test
    void enums_DebenContenerLosValoresEsperados() {
        assertEquals(2, NivelRiesgo.values().length);
        assertNotNull(NivelRiesgo.valueOf("SANO"));
        assertNotNull(NivelRiesgo.valueOf("RIESGO_AL_ALERGIA"));

        assertEquals(3, TipoComida.values().length);
        assertNotNull(TipoComida.valueOf("DESAYUNO"));
        assertNotNull(TipoComida.valueOf("ALMUERZO"));
        assertNotNull(TipoComida.valueOf("MERIENDA"));
    }
}