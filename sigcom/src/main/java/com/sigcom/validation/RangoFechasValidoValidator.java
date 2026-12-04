package com.sigcom.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RangoFechasValidoValidator implements ConstraintValidator<RangoFechasValido, ConRangoFechas> {

    @Override
    public boolean isValid(ConRangoFechas value, ConstraintValidatorContext context) {
        if (value == null || value.getFechaInicio() == null || value.getFechaFin() == null) {
            return true;
        }
        return !value.getFechaFin().isBefore(value.getFechaInicio());
    }
}
