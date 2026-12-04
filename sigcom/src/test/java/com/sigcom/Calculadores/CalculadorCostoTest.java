
package com.sigcom.Calculadores;

import com.sigcom.model.ConsumoDiario;
import com.sigcom.model.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculadorCostoTest {

    private CalculadorCosto calculadorCosto;
    private ConsumoDiario consumoOrdinarioAutorizado;
    private ConsumoDiario consumoEspecialAutorizado;
    private ConsumoDiario consumoNoAutorizado;

    @BeforeEach
    void setUp() {
        calculadorCosto = new CalculadorCosto();

        Menu menuOrdinario = new Menu();
        menuOrdinario.setNombre("Almuerzo Corriente");
        menuOrdinario.setEsEspecialAlergia(false);
        menuOrdinario.setPrecio(new BigDecimal("10000"));

        Menu menuEspecial = new Menu();
        menuEspecial.setNombre("Almuerzo Hipoalergénico");
        menuEspecial.setEsEspecialAlergia(true);
        menuEspecial.setPrecio(new BigDecimal("15000"));

        consumoOrdinarioAutorizado = new ConsumoDiario();
        consumoOrdinarioAutorizado.setMenu(menuOrdinario);
        consumoOrdinarioAutorizado.setFrecuencia(2); // 20.000
        consumoOrdinarioAutorizado.setAutorizado(true);

        consumoEspecialAutorizado = new ConsumoDiario();
        consumoEspecialAutorizado.setMenu(menuEspecial);
        consumoEspecialAutorizado.setFrecuencia(1); // 15.000
        consumoEspecialAutorizado.setAutorizado(true);

        consumoNoAutorizado = new ConsumoDiario();
        consumoNoAutorizado.setMenu(menuOrdinario);
        consumoNoAutorizado.setFrecuencia(3); // No debe sumarse por estar rechazado
        consumoNoAutorizado.setAutorizado(false);
    }

    @Test
    void calcularCostoMensualTotal_DebeSumarCostoFijoYConsumosAutorizados() {
        List<ConsumoDiario> consumos = List.of(
                consumoOrdinarioAutorizado,
                consumoEspecialAutorizado,
                consumoNoAutorizado
        );
        BigDecimal costoFijo = new BigDecimal("100000");

        BigDecimal total = calculadorCosto.calcularCostoMensualTotal(costoFijo, consumos);

        assertEquals(new BigDecimal("135000"), total);
    }

    @Test
    void calcularCostoMenusOrdinariosYEspeciales_DebeSepararPorTipo() {
        List<ConsumoDiario> consumos = List.of(
                consumoOrdinarioAutorizado,
                consumoEspecialAutorizado,
                consumoNoAutorizado
        );

        assertEquals(new BigDecimal("20000"), calculadorCosto.calcularCostoMenusOrdinarios(consumos));
        assertEquals(new BigDecimal("15000"), calculadorCosto.calcularCostoMenusEspeciales(consumos));
    }

    @Test
    void contarMenusPorTipo_DebeContarFrecuenciasSoloDeAutorizados() {
        List<ConsumoDiario> consumos = List.of(
                consumoOrdinarioAutorizado,
                consumoEspecialAutorizado,
                consumoNoAutorizado
        );

        assertEquals(2, calculadorCosto.contarMenusPorTipo(consumos, false));
        assertEquals(1, calculadorCosto.contarMenusPorTipo(consumos, true));
    }
}