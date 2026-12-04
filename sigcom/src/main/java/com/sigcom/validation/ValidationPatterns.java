package com.sigcom.validation;

public final class ValidationPatterns {

    public static final String DOCUMENTO_REGEX = "^[A-Za-z0-9-]{5,20}$";
    public static final String TELEFONO_REGEX = "^\\+?[0-9]{7,15}$";

    private ValidationPatterns() {
    }
}
