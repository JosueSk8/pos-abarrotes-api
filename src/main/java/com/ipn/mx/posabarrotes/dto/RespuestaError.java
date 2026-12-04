package com.ipn.mx.posabarrotes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

/** Cuerpo que se devuelve cuando una petición no se puede atender. */
@Getter
@AllArgsConstructor
@Schema(description = "Respuesta de error")
public class RespuestaError {

    @Schema(example = "error")
    private String estado;

    @Schema(example = "No se encontró la categoría con id 99")
    private String mensaje;
}
