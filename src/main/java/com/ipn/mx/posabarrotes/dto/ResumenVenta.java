package com.ipn.mx.posabarrotes.dto;

import com.ipn.mx.posabarrotes.modelo.entidades.DetalleVenta;
import com.ipn.mx.posabarrotes.modelo.entidades.Venta;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/** Resultado de registrar una venta, incluyendo el estado del correo del ticket. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Venta registrada con sus renglones")
public class ResumenVenta {

    private Venta venta;
    private List<DetalleVenta> detalles;

    @Schema(description = "Indica si el ticket se envió por correo al cliente")
    private boolean correoEnviado;

    @Schema(example = "Ticket enviado a maria.hl@gmail.com")
    private String mensajeCorreo;
}
