package com.sigcom.exception;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@WebMvcTest(controllers = GlobalExceptionHandlerTest.DummyController.class)
@Import({GlobalExceptionHandler.class, GlobalExceptionHandlerTest.DummyController.class})
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void retorna404CuandoNoExisteRecurso() throws Exception {
        mockMvc.perform(get("/test-errors/not-found/15"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.codigo").value("RECURSO_NO_ENCONTRADO"))
                .andExpect(jsonPath("$.mensaje").value("Niño no encontrado con id: 15"))
                .andExpect(jsonPath("$.ruta").value("/test-errors/not-found/15"));
    }

    @Test
    void retorna409CuandoHayRecursoDuplicado() throws Exception {
        mockMvc.perform(get("/test-errors/duplicate"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.codigo").value("CONFLICTO_DATOS"))
                .andExpect(jsonPath("$.mensaje").value("Ya existe un niño con ese documento."));
    }

    @Test
    void retorna422CuandoFallaReglaDeNegocio() throws Exception {
        mockMvc.perform(get("/test-errors/business"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.codigo").value("REGLA_NEGOCIO"));
    }

    @Test
    void retorna422ConCodigoAlergenoCuandoHayConflictoDeAlergia() throws Exception {
        mockMvc.perform(get("/test-errors/allergy"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.codigo").value("ALERGENO_DETECTADO"));
    }

    @Test
    void retorna422ConCodigoRecogidaCuandoPersonaNoEstaAutorizada() throws Exception {
        mockMvc.perform(get("/test-errors/pickup"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.codigo").value("RECOGIDA_NO_AUTORIZADA"));
    }

    @Test
    void retorna409CuandoHayConflictoDeIntegridad() throws Exception {
        mockMvc.perform(get("/test-errors/conflict"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.codigo").value("CONFLICTO_DATOS"));
    }

    @Test
    void retorna400ConDetalleDeCamposCuandoFallaValidacion() throws Exception {
        mockMvc.perform(post("/test-errors/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre": ""}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.codigo").value("VALIDACION_FALLIDA"))
                .andExpect(jsonPath("$.errores[0].campo").value("nombre"));
    }

    @Test
    void retorna400CuandoJsonEsInvalido() throws Exception {
        mockMvc.perform(post("/test-errors/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{json-malo"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("JSON_INVALIDO"));
    }

    @Test
    void retorna400CuandoTipoDeParametroEsInvalido() throws Exception {
        mockMvc.perform(get("/test-errors/not-found/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("PARAMETRO_INVALIDO"));
    }

    @Test
    void retorna500SeguroSinFiltrarDetallesInternos() throws Exception {
        mockMvc.perform(get("/test-errors/unexpected"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.codigo").value("ERROR_INTERNO"))
                .andExpect(jsonPath("$.mensaje").value(
                        "Ocurrió un error interno inesperado. Intente nuevamente más tarde."));
    }

    @RestController
    @RequestMapping("/test-errors")
    static class DummyController {

        @GetMapping("/not-found/{id}")
        public void notFound(@PathVariable Long id) {
            throw new RecursoNoEncontradoException("Niño", id);
        }

        @GetMapping("/duplicate")
        public void duplicate() {
            throw new RecursoDuplicadoException("Ya existe un niño con ese documento.");
        }

        @GetMapping("/business")
        public void business() {
            throw new ReglaNegocioException("El menor debe tener al menos un responsable de pago.");
        }

        @GetMapping("/allergy")
        public void allergy() {
            throw new ConflictoAlergiaException("El menú contiene maní, ingrediente prohibido para el menor.");
        }

        @GetMapping("/pickup")
        public void pickup() {
            throw new RecogidaNoAutorizadaException("La persona no está autorizada para recoger al menor.");
        }

        @GetMapping("/conflict")
        public void conflict() {
            throw new DataIntegrityViolationException("Unique index violation on NINO(DOCUMENTO_IDENTIDAD)");
        }

        @PostMapping("/validate")
        public void validate(@Valid @RequestBody DummyRequest body) {
        }

        @GetMapping("/unexpected")
        public void unexpected() {
            throw new IllegalStateException("Detalle interno sensible");
        }
    }

    record DummyRequest(@NotBlank(message = "El nombre es obligatorio") String nombre) {
    }
}
