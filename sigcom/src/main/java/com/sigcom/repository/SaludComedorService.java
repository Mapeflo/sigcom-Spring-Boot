
package com.sigcom.repository;

import com.sigcom.dto.*;
import java.math.BigDecimal;
import java.util.List;

public interface SaludComedorService {
    IngredienteResponse crearIngrediente(IngredienteRequest request);
    IngredienteResponse obtenerIngredientePorId(Long id);
    List<IngredienteResponse> listarIngredientes();
    IngredienteResponse actualizarIngrediente(Long id, IngredienteRequest request);
    void eliminarIngrediente(Long id);

    MenuResponse crearMenu(MenuRequest request);
    MenuResponse obtenerMenuPorId(Long id);
    List<MenuResponse> listarMenus();
    MenuResponse actualizarMenu(Long id, MenuRequest request);
    void eliminarMenu(Long id);
    List<MenuResponse> consultarMenusSegurosParaNino(Long ninoId);

    FichaSaludResponse guardarOActualizarFichaSalud(FichaSaludRequest request);
    FichaSaludResponse obtenerFichaPorNino(Long ninoId);
    List<FichaSaludResponse> listarNinosPorRequerimientoEspecial(boolean requiereEspecial);
    void eliminarFichaSalud(Long id);

    ConsumoDiarioResponse registrarConsumo(ConsumoDiarioRequest request);
    List<ConsumoDiarioResponse> listarConsumosPorNino(Long ninoId);
    FacturacionMensualResponse calcularFacturacionMensual(Long ninoId, int mes, int anio, BigDecimal costoFijoMensual);
}