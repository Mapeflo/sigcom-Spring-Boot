package com.sigcom.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.sigcom.dto.IngredienteRequest;
import com.sigcom.exception.GlobalExceptionHandler;
import com.sigcom.exception.RecursoDuplicadoException;
import com.sigcom.exception.RecursoNoEncontradoException;
import com.sigcom.exception.ReglaNegocioException;
import com.sigcom.service.NinoService;
import com.sigcom.service.SaludComedorService;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = {
        NinoController.class,
        IngredienteController.class,
        MenuController.class,
        SaludComedorController.class
})
@Import(GlobalExceptionHandler.class)
class ControllerErrorResponsesTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private NinoService ninoService;

    @MockitoBean
    private SaludComedorService saludComedorService;

    @Test
    void ninoPorIdInexistenteRetorna404ConFormatoApiError() throws Exception {
        when(ninoService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/ninos/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.codigo").value("RECURSO_NO_ENCONTRADO"))
                .andExpect(jsonPath("$.mensaje").value("Niño no encontrado con id: 99"))
                .andExpect(jsonPath("$.ruta").value("/api/ninos/99"));
    }

    @Test
    void crearNinoConDocumentoYTelefonoInvalidosRetorna400() throws Exception {
        mockMvc.perform(post("/api/ninos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nombreCompleto": "Ana Perez",
                                  "documentoIdentidad": "12#",
                                  "telefonoContacto": "abc"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("VALIDACION_FALLIDA"))
                .andExpect(jsonPath("$.errores.length()").value(2));
    }

    @Test
    void crearIngredienteVacioRetorna400() throws Exception {
        mockMvc.perform(post("/api/ingredientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre": "", "alergenoComun": true}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("VALIDACION_FALLIDA"))
                .andExpect(jsonPath("$.errores[0].campo").value("nombre"));
    }

    @Test
    void crearIngredienteDuplicadoRetorna409() throws Exception {
        when(saludComedorService.crearIngrediente(any(IngredienteRequest.class)))
                .thenThrow(new RecursoDuplicadoException("Ya existe un ingrediente con el nombre: Mani"));

        mockMvc.perform(post("/api/ingredientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre": "Mani", "alergenoComun": true}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.codigo").value("CONFLICTO_DATOS"));
    }

    @Test
    void crearMenuConPrecioNegativoRetorna400() throws Exception {
        mockMvc.perform(post("/api/menus")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nombre": "Almuerzo especial",
                                  "tipoComida": "ALMUERZO",
                                  "precio": -500
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("VALIDACION_FALLIDA"))
                .andExpect(jsonPath("$.errores[0].campo").value("precio"));
    }

    @Test
    void menuInexistenteRetorna404() throws Exception {
        when(saludComedorService.obtenerMenuPorId(44L))
                .thenThrow(new RecursoNoEncontradoException("Menú", 44L));

        mockMvc.perform(get("/api/menus/44"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.codigo").value("RECURSO_NO_ENCONTRADO"));
    }

    @Test
    void registrarConsumoInvalidoRetorna400() throws Exception {
        mockMvc.perform(post("/api/salud-comedor/consumos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"fichaSaludId": null, "menuId": 1, "frecuencia": 0}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("VALIDACION_FALLIDA"))
                .andExpect(jsonPath("$.errores.length()").value(2));
    }

    @Test
    void facturacionConMesInvalidoRetorna422() throws Exception {
        when(saludComedorService.calcularFacturacionMensual(anyLong(), anyInt(), anyInt(), any(BigDecimal.class)))
                .thenThrow(new ReglaNegocioException("El mes debe estar entre 1 y 12."));

        mockMvc.perform(get("/api/salud-comedor/facturacion/nino/1?mes=13&anio=2026"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.codigo").value("REGLA_NEGOCIO"));
    }
}
