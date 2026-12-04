package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.excepciones.CorreoException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.regex.Pattern;

/** Envío de correos por SMTP con JavaMailSender y MimeMessageHelper. */
@Service
public class CorreoServiceImpl implements CorreoService {

    private static final Pattern FORMATO_CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private final JavaMailSender mailSender;
    private final String remitente;

    public CorreoServiceImpl(JavaMailSender mailSender, @Value("${app.mail.from:}") String remitente) {
        this.mailSender = mailSender;
        this.remitente = remitente;
    }

    @Override
    public void enviar(String destinatario, String asunto, String mensaje, MultipartFile adjunto) {
        validar(destinatario, asunto, mensaje);

        try {
            MimeMessage correo = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(correo, true, "UTF-8");
            helper.setFrom(remitente);
            helper.setTo(destinatario.trim());
            helper.setSubject(asunto);
            helper.setText(mensaje);

            if (adjunto != null && !adjunto.isEmpty()) {
                String nombre = adjunto.getOriginalFilename() != null ? adjunto.getOriginalFilename() : "adjunto";
                String tipo = adjunto.getContentType() != null ? adjunto.getContentType() : "application/octet-stream";
                helper.addAttachment(nombre, new ByteArrayResource(adjunto.getBytes()), tipo);
            }
            mailSender.send(correo);
        } catch (MessagingException | IOException | MailException e) {
            throw new CorreoException("No se pudo enviar el correo: " + e.getMessage(), e);
        }
    }

    private void validar(String destinatario, String asunto, String mensaje) {
        if (remitente == null || remitente.isBlank()) {
            throw new CorreoException("El servidor no tiene configurado el SMTP (variables SMTP_USER y SMTP_PASSWORD)");
        }
        if (destinatario == null || !FORMATO_CORREO.matcher(destinatario.trim()).matches()) {
            throw new IllegalArgumentException("El destinatario no es un correo válido");
        }
        if (asunto == null || asunto.isBlank()) {
            throw new IllegalArgumentException("El asunto no puede estar vacío");
        }
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }
    }
}
