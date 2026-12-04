package com.ipn.mx.posabarrotes.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/estado")
@Tag(name = "Estado", description = "Verificación de que el servicio está activo")
public class EstadoController {

    @Operation(summary = "Verificar el estado del servicio")
    @ApiResponse(responseCode = "200", description = "El servicio está activo")
    @GetMapping
    public Map<String, String> estado() {
        return Map.of("estado", "ok", "servicio", "API del POS Abarrotes La Esperanza");
    }
}
