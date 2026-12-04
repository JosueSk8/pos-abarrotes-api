package com.ipn.mx.posabarrotes.excepciones;

/** Se lanza cuando una operación incumple una regla del negocio. */
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
