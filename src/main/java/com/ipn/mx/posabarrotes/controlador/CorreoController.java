package com.ipn.mx.posabarrotes.controlador;

import com.ipn.mx.posabarrotes.dto.RespuestaCorreo;
import com.ipn.mx.posabarrotes.dto.RespuestaError;
import com.ipn.mx.posabarrotes.servicio.CorreoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/correos")
@Tag(name = "Correos", description = "Envío de correos electrónicos por SMTP")
public class CorreoController {

    private final CorreoService correoService;

    public CorreoController(CorreoService correoService) {
        this.correoService = correoService;
    }

    @Operation(summary = "Enviar un correo electrónico",
            description = "Envía un correo con asunto y mensaje. Opcionalmente puede incluir un archivo adjunto "
                    + "(formato multipart/form-data).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Correo enviado correctamente",
                    content = @Content(schema = @Schema(implementation = RespuestaCorreo.class))),
            @ApiResponse(responseCode = "400", description = "Datos incompletos o inválidos",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "413", description = "El archivo supera los 5 MB",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "500", description = "Error de configuración o de conexión con el servidor SMTP",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping(value = "/enviar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<RespuestaCorreo> enviar(
            @Parameter(description = "Correo del destinatario", example = "alumno@gmail.com")
            @RequestParam("destinatario") String destinatario,
            @Parameter(description = "Asunto del correo", example = "Promociones de la semana")
            @RequestParam("asunto") String asunto,
            @Parameter(description = "Cuerpo del mensaje", example = "Hola, te compartimos las ofertas de la semana.")
            @RequestParam("mensaje") String mensaje,
            @Parameter(description = "Archivo adjunto (opcional)")
            @RequestParam(value = "archivo", required = false) MultipartFile archivo) {

        correoService.enviar(destinatario, asunto, mensaje, archivo);

        String adjunto = (archivo != null && !archivo.isEmpty()) ? archivo.getOriginalFilename() : null;
        return ResponseEntity.ok(new RespuestaCorreo("ok", "Correo enviado correctamente", destinatario, adjunto));
    }
}
