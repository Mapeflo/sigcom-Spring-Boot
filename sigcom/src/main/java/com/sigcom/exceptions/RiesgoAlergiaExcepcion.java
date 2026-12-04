package main.java.com.sigcom.exceptions;

public class RiesgoAlergiaExcepcion extends main.java.com.sigcom.exceptions.DomainException {

    private static final String RIESGO_AL_ALERGIA_COMIDA = "El Niño no puede consumir el menú, hay ingredientes que es alergico";


    public RiesgoAlergiaExcepcion(String message) {
        super(message);
    }



    public static RiesgoAlergiaExcepcion cantidadRequerida(final String valorInvalido) {
        return new RiesgoAlergiaExcepcion(String.format(RIESGO_AL_ALERGIA_COMIDA, valorInvalido));
    }

}
