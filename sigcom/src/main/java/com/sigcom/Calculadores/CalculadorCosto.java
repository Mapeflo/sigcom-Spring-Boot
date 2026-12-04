package com.sigcom.Calculadores;

import com.sigcom.model.ConsumoDiario;
import java.math.BigDecimal;
import java.util.List;

public class CalculadorCosto {

    public BigDecimal calcularCostoMensualTotal(BigDecimal costoFijoMensual, List<ConsumoDiario> consumosDelMes) {
        BigDecimal totalComidas = calcularCostoComidas(consumosDelMes);
        return costoFijoMensual.add(totalComidas);
    }

    public BigDecimal calcularCostoComidas(List<ConsumoDiario> consumosDelMes) {
        return consumosDelMes.stream()
                .filter(ConsumoDiario::isAutorizado)
                .map(this::calcularSubtotalConsumo)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularCostoMenusOrdinarios(List<ConsumoDiario> consumosDelMes) {
        return consumosDelMes.stream()
                .filter(ConsumoDiario::isAutorizado)
                .filter(c -> !c.getMenu().isEsEspecialAlergia())
                .map(this::calcularSubtotalConsumo)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularCostoMenusEspeciales(List<ConsumoDiario> consumosDelMes) {
        return consumosDelMes.stream()
                .filter(ConsumoDiario::isAutorizado)
                .filter(c -> c.getMenu().isEsEspecialAlergia())
                .map(this::calcularSubtotalConsumo)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int contarMenusPorTipo(List<ConsumoDiario> consumosDelMes, boolean esEspecialAlergia) {
        return consumosDelMes.stream()
                .filter(ConsumoDiario::isAutorizado)
                .filter(c -> c.getMenu().isEsEspecialAlergia() == esEspecialAlergia)
                .mapToInt(ConsumoDiario::getFrecuencia)
                .sum();
    }

    private BigDecimal calcularSubtotalConsumo(ConsumoDiario consumo) {
        BigDecimal precioUnitario = consumo.getMenu().getPrecio();
        BigDecimal frecuencia = BigDecimal.valueOf(consumo.getFrecuencia());
        return precioUnitario.multiply(frecuencia);
    }
}