package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.dto.ResumenVenta;
import com.ipn.mx.posabarrotes.modelo.entidades.Cliente;
import com.ipn.mx.posabarrotes.modelo.entidades.DetalleVenta;
import com.ipn.mx.posabarrotes.modelo.entidades.Venta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

/** Envía por correo el ticket de las ventas registradas. */
@Service
public class NotificacionService {

    private static final Logger LOG = LoggerFactory.getLogger(NotificacionService.class);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final CorreoService correoService;

    public NotificacionService(CorreoService correoService) {
        this.correoService = correoService;
    }

    /**
     * Intenta enviar el ticket al correo del cliente. Si falla, la venta no se cancela:
     * solo se informa en la respuesta que el correo no pudo enviarse.
     */
    public void enviarTicket(ResumenVenta resumen) {
        Venta venta = resumen.getVenta();
        Cliente cliente = venta.getCliente();

        if (cliente == null || cliente.getCorreo() == null || cliente.getCorreo().isBlank()) {
            resumen.setCorreoEnviado(false);
            resumen.setMensajeCorreo("La venta no tiene un cliente con correo registrado");
            return;
        }

        try {
            correoService.enviar(cliente.getCorreo(),
                    "Ticket de compra #" + venta.getIdVenta() + " - Abarrotes La Esperanza",
                    construirTicket(resumen), null);
            resumen.setCorreoEnviado(true);
            resumen.setMensajeCorreo("Ticket enviado a " + cliente.getCorreo());
        } catch (RuntimeException e) {
            LOG.warn("No se pudo enviar el ticket de la venta {}: {}", venta.getIdVenta(), e.getMessage());
            resumen.setCorreoEnviado(false);
            resumen.setMensajeCorreo("La venta se registró, pero no se pudo enviar el correo: " + e.getMessage());
        }
    }

    private String construirTicket(ResumenVenta resumen) {
        Venta venta = resumen.getVenta();
        StringBuilder sb = new StringBuilder();
        sb.append("Abarrotes La Esperanza\nTicket de compra\n\n");
        sb.append("Folio: ").append(venta.getIdVenta()).append('\n');
        sb.append("Fecha: ").append(venta.getFechaVenta().format(FORMATO_FECHA)).append('\n');
        sb.append("Atendió: ").append(venta.getEmpleado().getNombre()).append(' ')
                .append(venta.getEmpleado().getApellido()).append('\n');
        sb.append("Método de pago: ").append(venta.getMetodoPago().getNombre()).append("\n\n");

        for (DetalleVenta d : resumen.getDetalles()) {
            sb.append(d.getCantidad()).append(" x ").append(d.getProducto().getNombre())
                    .append("  $").append(d.getSubtotal()).append('\n');
        }

        sb.append("\nSubtotal: $").append(venta.getSubtotal()).append('\n');
        sb.append("IVA: $").append(venta.getIva()).append('\n');
        sb.append("Total: $").append(venta.getTotal()).append("\n\n");
        sb.append("Gracias por su compra.");
        return sb.toString();
    }
}
