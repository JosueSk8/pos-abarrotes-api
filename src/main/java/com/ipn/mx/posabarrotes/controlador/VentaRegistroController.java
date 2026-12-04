package com.ipn.mx.posabarrotes.controlador;

import com.ipn.mx.posabarrotes.dto.RegistroVentaRequest;
import com.ipn.mx.posabarrotes.dto.RespuestaError;
import com.ipn.mx.posabarrotes.dto.ResumenVenta;
import com.ipn.mx.posabarrotes.servicio.NotificacionService;
import com.ipn.mx.posabarrotes.servicio.VentaRegistroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ventas")
@Tag(name = "Ventas", description = "Operaciones CRUD de las ventas y registro de una venta completa")
public class VentaRegistroController {

    private final VentaRegistroService registroService;
    private final NotificacionService notificacionService;

    public VentaRegistroController(VentaRegistroService registroService, NotificacionService notificacionService) {
        this.registroService = registroService;
        this.notificacionService = notificacionService;
    }

    @Operation(summary = "Registrar una venta completa",
            description = "Valida las existencias, calcula subtotal, IVA y total, guarda la venta con sus renglones, "
                    + "descuenta el inventario y, si el cliente tiene correo, le envía el ticket por correo electrónico.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Venta registrada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o stock insuficiente",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "404", description = "Empleado, método de pago, cliente o producto inexistente",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping("/registrar")
    public ResponseEntity<ResumenVenta> registrar(@Valid @RequestBody RegistroVentaRequest solicitud) {
        ResumenVenta resumen = registroService.registrar(solicitud);
        notificacionService.enviarTicket(resumen);
        return ResponseEntity.status(HttpStatus.CREATED).body(resumen);
    }
}
