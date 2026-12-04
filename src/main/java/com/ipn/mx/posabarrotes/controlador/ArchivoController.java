package com.ipn.mx.posabarrotes.controlador;

import com.ipn.mx.posabarrotes.dto.ArchivoInfo;
import com.ipn.mx.posabarrotes.dto.RespuestaError;
import com.ipn.mx.posabarrotes.modelo.entidades.Archivo;
import com.ipn.mx.posabarrotes.servicio.ArchivoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.InvalidMediaTypeException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/archivos")
@Tag(name = "Archivos", description = "Subida, consulta, descarga y eliminación de archivos")
public class ArchivoController {

    private final ArchivoService servicio;

    public ArchivoController(ArchivoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Subir un archivo",
            description = "Guarda un archivo (máximo 5 MB) en la base de datos. Opcionalmente se puede asociar a un producto.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Archivo guardado correctamente"),
            @ApiResponse(responseCode = "400", description = "Archivo ausente o vacío",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "404", description = "El producto indicado no existe",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "413", description = "El archivo supera los 5 MB",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ArchivoInfo> subir(
            @Parameter(description = "Archivo a guardar (imagen, PDF, etc.)")
            @RequestParam("archivo") MultipartFile archivo,
            @Parameter(description = "Producto al que se asocia el archivo (opcional)", example = "1")
            @RequestParam(value = "idProducto", required = false) Integer idProducto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.subir(archivo, idProducto));
    }

    @Operation(summary = "Listar archivos",
            description = "Devuelve los datos de los archivos guardados (sin su contenido). Se puede filtrar por producto.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public List<ArchivoInfo> listar(
            @Parameter(description = "Filtrar por producto (opcional)", example = "1")
            @RequestParam(value = "idProducto", required = false) Integer idProducto) {
        return servicio.listar(idProducto);
    }

    @Operation(summary = "Consultar los datos de un archivo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Archivo encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe un archivo con ese id",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @GetMapping("/{id}")
    public ArchivoInfo obtener(
            @Parameter(description = "Identificador del archivo", example = "1")
            @PathVariable("id") Integer id) {
        return servicio.obtenerInfo(id);
    }

    @Operation(summary = "Descargar un archivo",
            description = "Devuelve el contenido del archivo con su tipo original.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contenido del archivo",
                    content = @Content(mediaType = "application/octet-stream")),
            @ApiResponse(responseCode = "404", description = "No existe un archivo con ese id",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @GetMapping("/{id}/descargar")
    public ResponseEntity<byte[]> descargar(
            @Parameter(description = "Identificador del archivo", example = "1")
            @PathVariable("id") Integer id) {
        Archivo archivo = servicio.obtenerContenido(id);

        MediaType tipo = MediaType.APPLICATION_OCTET_STREAM;
        if (archivo.getTipoContenido() != null) {
            try {
                tipo = MediaType.parseMediaType(archivo.getTipoContenido());
            } catch (InvalidMediaTypeException e) {
                tipo = MediaType.APPLICATION_OCTET_STREAM;
            }
        }

        ContentDisposition disposicion = ContentDisposition.attachment()
                .filename(archivo.getNombreOriginal(), StandardCharsets.UTF_8).build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposicion.toString())
                .contentType(tipo)
                .body(archivo.getContenido());
    }

    @Operation(summary = "Eliminar un archivo")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Archivo eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe un archivo con ese id",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador del archivo", example = "1")
            @PathVariable("id") Integer id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
