package com.ipn.mx.posabarrotes.servicio;

import org.springframework.web.multipart.MultipartFile;

public interface CorreoService {

    /** Envía un correo de texto; el adjunto es opcional (puede ser null). */
    void enviar(String destinatario, String asunto, String mensaje, MultipartFile adjunto);
}
