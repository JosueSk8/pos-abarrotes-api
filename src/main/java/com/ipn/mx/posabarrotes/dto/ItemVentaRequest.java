package com.ipn.mx.posabarrotes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Producto y cantidad que se quieren vender. */
@Getter
@Setter
@NoArgsConstructor
public class ItemVentaRequest {

    @NotNull(message = "El idProducto es obligatorio")
    @Schema(example = "1")
    private Integer idProducto;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    @Schema(example = "2")
    private Integer cantidad;
}
