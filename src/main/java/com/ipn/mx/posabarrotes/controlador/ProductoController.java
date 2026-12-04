package com.ipn.mx.posabarrotes.controlador;

import com.ipn.mx.posabarrotes.dto.RespuestaError;
import com.ipn.mx.posabarrotes.modelo.entidades.Producto;
import com.ipn.mx.posabarrotes.servicio.ProductoService;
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
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Operaciones CRUD de los productos")
public class ProductoController {

    private final ProductoService servicio;

    public ProductoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Listar los productos", description = "Devuelve todos los registros de los productos.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public List<Producto> listar() {
        return servicio.listar();
    }

    @Operation(summary = "Consultar el producto por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Registro encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe el producto con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @GetMapping("/{id}")
    public Producto obtener(
            @Parameter(description = "Identificador de el producto", example = "1")
            @PathVariable("id") Integer id) {
        return servicio.obtener(id);
    }

    @Operation(summary = "Registrar el producto",
            description = "Crea un registro nuevo. El id lo genera la base de datos.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Registro creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "Dato duplicado o registro relacionado inexistente", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto entidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(entidad));
    }

    @Operation(summary = "Actualizar el producto",
            description = "Reemplaza los datos del registro indicado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Registro actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "404", description = "No existe el producto con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "Dato duplicado o registro relacionado inexistente", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PutMapping("/{id}")
    public Producto actualizar(
            @Parameter(description = "Identificador de el producto", example = "1")
            @PathVariable("id") Integer id,
            @Valid @RequestBody Producto entidad) {
        return servicio.actualizar(id, entidad);
    }

    @Operation(summary = "Eliminar el producto")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Registro eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe el producto con ese id", content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "409", description = "No se puede eliminar porque tiene registros relacionados", content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador de el producto", example = "1")
            @PathVariable("id") Integer id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Listar productos con stock bajo",
            description = "Devuelve los productos cuyas existencias son menores o iguales al stock mínimo.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping("/stock-bajo")
    public List<Producto> stockBajo() {
        return servicio.stockBajo();
    }
}
