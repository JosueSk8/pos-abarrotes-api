package com.ipn.mx.posabarrotes.controlador;

import com.ipn.mx.posabarrotes.dto.RespuestaError;
import com.ipn.mx.posabarrotes.modelo.entidades.Empleado;
import com.ipn.mx.posabarrotes.servicio.EmpleadoService;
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
@RequestMapping("/api/empleados")
@Tag(name = "Empleados", description = "Operaciones CRUD de los empleados")
public class EmpleadoController {

    private final EmpleadoService servicio;

    public EmpleadoController(EmpleadoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Listar los empleados", description = "Devuelve todos los registros de los empleados.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public List<Empleado> listar() {
        return servicio.listar();
    }

    @Operation(summary = "Consultar el empleado por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Registro encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe el empleado con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @GetMapping("/{id}")
    public Empleado obtener(
            @Parameter(description = "Identificador de el empleado", example = "1")
            @PathVariable("id") Integer id) {
        return servicio.obtener(id);
    }

    @Operation(summary = "Registrar el empleado",
            description = "Crea un registro nuevo. El id lo genera la base de datos.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Registro creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "Dato duplicado o registro relacionado inexistente", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping
    public ResponseEntity<Empleado> crear(@Valid @RequestBody Empleado entidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(entidad));
    }

    @Operation(summary = "Actualizar el empleado",
            description = "Reemplaza los datos del registro indicado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Registro actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "404", description = "No existe el empleado con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "Dato duplicado o registro relacionado inexistente", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PutMapping("/{id}")
    public Empleado actualizar(
            @Parameter(description = "Identificador de el empleado", example = "1")
            @PathVariable("id") Integer id,
            @Valid @RequestBody Empleado entidad) {
        return servicio.actualizar(id, entidad);
    }

    @Operation(summary = "Eliminar el empleado")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Registro eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe el empleado con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "No se puede eliminar porque tiene registros relacionados", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador de el empleado", example = "1")
            @PathVariable("id") Integer id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
