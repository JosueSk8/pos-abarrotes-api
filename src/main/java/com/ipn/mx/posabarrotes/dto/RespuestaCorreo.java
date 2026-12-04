package com.ipn.mx.posabarrotes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "Respuesta cuando el correo se envía correctamente")
public class RespuestaCorreo {

    @Schema(example = "ok")
    private String estado;

    @Schema(example = "Correo enviado correctamente")
    private String mensaje;

    @Schema(example = "cliente@gmail.com")
    private String destinatario;

    @Schema(description = "Nombre del archivo adjunto, si se envió alguno", example = "lista-precios.pdf")
    private String adjunto;
}
