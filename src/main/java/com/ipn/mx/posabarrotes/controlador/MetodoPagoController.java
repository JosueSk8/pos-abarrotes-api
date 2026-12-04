package com.ipn.mx.posabarrotes.controlador;

import com.ipn.mx.posabarrotes.dto.RespuestaError;
import com.ipn.mx.posabarrotes.modelo.entidades.MetodoPago;
import com.ipn.mx.posabarrotes.servicio.MetodoPagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/metodos-pago")
@Tag(name = "Métodos de pago", description = "Operaciones CRUD de los métodos de pago")
public class MetodoPagoController {

    private final MetodoPagoService servicio;

    public MetodoPagoController(MetodoPagoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Listar los métodos de pago", description = "Devuelve todos los registros de los métodos de pago.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public List<MetodoPago> listar() {
        return servicio.listar();
    }

    @Operation(summary = "Consultar el método de pago por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Registro encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe el método de pago con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @GetMapping("/{id}")
    public MetodoPago obtener(
            @Parameter(description = "Identificador de el método de pago", example = "1")
            @PathVariable("id") Integer id) {
        return servicio.obtener(id);
    }

    @Operation(summary = "Registrar el método de pago",
            description = "Crea un registro nuevo. El id lo genera la base de datos.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Registro creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "Dato duplicado o registro relacionado inexistente", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping
    public ResponseEntity<MetodoPago> crear(@Valid @RequestBody MetodoPago entidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(entidad));
    }

    @Operation(summary = "Actualizar el método de pago",
            description = "Reemplaza los datos del registro indicado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Registro actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "404", description = "No existe el método de pago con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "Dato duplicado o registro relacionado inexistente", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PutMapping("/{id}")
    public MetodoPago actualizar(
            @Parameter(description = "Identificador de el método de pago", example = "1")
            @PathVariable("id") Integer id,
            @Valid @RequestBody MetodoPago entidad) {
        return servicio.actualizar(id, entidad);
    }

    @Operation(summary = "Eliminar el método de pago")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Registro eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe el método de pago con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "No se puede eliminar porque tiene registros relacionados", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador de el método de pago", example = "1")
            @PathVariable("id") Integer id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
