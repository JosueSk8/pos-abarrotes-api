package com.ipn.mx.posabarrotes.excepciones;

/** Se lanza cuando falla la configuración o el envío de un correo. */
public class CorreoException extends RuntimeException {

    public CorreoException(String mensaje) {
        super(mensaje);
    }

    public CorreoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
