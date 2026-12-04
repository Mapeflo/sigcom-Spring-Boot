package com.sigcom.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sigcom.exception.ReglaNegocioException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ValidacionesComunesTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void aceptaDocumentoYTelefonoValidos() {
        PersonaDto dto = new PersonaDto("1047123456", "+57 300-1234567");
        assertThat(validator.validate(dto)).isEmpty();
    }

    @Test
    void ignoraNulosYVaciosParaNoDuplicarConNotBlank() {
        PersonaDto dto = new PersonaDto("   ", null);
        assertThat(validator.validate(dto)).isEmpty();
    }

    @Test
    void rechazaDocumentoYTelefonoInvalidos() {
        PersonaDto dto = new PersonaDto("12#", "abc123");
        assertThat(validator.validate(dto)).hasSize(2);
    }

    @Test
    void aceptaRangoFechasCoherente() {
        PeriodoDto dto = new PeriodoDto(LocalDate.of(2026, 1, 10), LocalDate.of(2026, 12, 10));
        assertThat(validator.validate(dto)).isEmpty();
    }

    @Test
    void rechazaFechaFinAnteriorAFechaInicio() {
        PeriodoDto dto = new PeriodoDto(LocalDate.of(2026, 6, 10), LocalDate.of(2026, 5, 1));
        assertThat(validator.validate(dto)).hasSize(1);
    }

    @Test
    void normalizaTextoYDocumentoEnValidationUtils() {
        assertThat(ValidationUtils.normalizarTexto("  Ana Perez  ")).isEqualTo("Ana Perez");
        assertThat(ValidationUtils.normalizarDocumento("  cc1047  ")).isEqualTo("CC1047");
        assertThatThrownBy(() -> ValidationUtils.exigirNoVacio("  ", "El campo es requerido."))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessage("El campo es requerido.");
    }

    record PersonaDto(
            @DocumentoValido String documento,
            @TelefonoValido String telefono
    ) {
    }

    @RangoFechasValido
    static class PeriodoDto implements ConRangoFechas {

        private final LocalDate fechaInicio;
        private final LocalDate fechaFin;

        PeriodoDto(LocalDate fechaInicio, LocalDate fechaFin) {
            this.fechaInicio = fechaInicio;
            this.fechaFin = fechaFin;
        }

        @Override
        public LocalDate getFechaInicio() {
            return fechaInicio;
        }

        @Override
        public LocalDate getFechaFin() {
            return fechaFin;
        }
    }
}
