package com.ipn.mx.posabarrotes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/** Datos necesarios para registrar una venta completa. */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Solicitud para registrar una venta con sus productos")
public class RegistroVentaRequest {

    @Schema(description = "Cliente (opcional). Si tiene correo, se le envía el ticket", example = "1")
    private Integer idCliente;

    @NotNull(message = "El idEmpleado es obligatorio")
    @Schema(example = "2")
    private Integer idEmpleado;

    @NotNull(message = "El idMetodoPago es obligatorio")
    @Schema(example = "1")
    private Integer idMetodoPago;

    @NotEmpty(message = "La venta debe incluir al menos un producto")
    @Valid
    private List<ItemVentaRequest> productos;
}
