package com.ipn.mx.posabarrotes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

/** Datos de un archivo guardado (sin su contenido binario). */
@Getter
@AllArgsConstructor
@Schema(description = "Información de un archivo almacenado")
public class ArchivoInfo {

    private Integer idArchivo;
    private String nombreOriginal;
    private String tipoContenido;
    private Long tamanoBytes;
    private LocalDateTime fechaSubida;

    @Schema(description = "Producto al que está asociado, si lo tiene")
    private Integer idProducto;
}
