package com.ipn.mx.posabarrotes.excepciones;

/** Se lanza cuando no existe el registro solicitado. */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
