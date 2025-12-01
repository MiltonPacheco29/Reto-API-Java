package co.com.bancolombia.model.shared.exception.model;

import lombok.experimental.UtilityClass;

@UtilityClass
public class InternalMessage {
    public static final String UNKNOWN_ERROR = "Error desconocido no tratado";
    public static final String MALFORMED_REQUEST_ERROR = "Campos del request no cumplen con el formato esperado";
}