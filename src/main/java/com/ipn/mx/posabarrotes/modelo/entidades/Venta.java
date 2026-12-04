package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Encabezado de una transacción de venta. */
@Entity
@Table(name = "ventas")
@Getter
@Setter
@NoArgsConstructor
public class Venta implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idVenta;

    @Column(name = "fecha_venta", nullable = false)
    @Schema(description = "Fecha y hora de la venta; si se omite se usa la actual", example = "2026-12-04T10:15:00")
    private LocalDateTime fechaVenta;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    @Schema(description = "Cliente (opcional: venta a público general). Basta con enviar su idCliente")
    private Cliente cliente;

    @NotNull(message = "El empleado es obligatorio")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_empleado", nullable = false)
    @Schema(description = "Empleado que atendió la venta. Basta con enviar su idEmpleado")
    private Empleado empleado;

    @NotNull(message = "El método de pago es obligatorio")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_metodo_pago", nullable = false)
    @Schema(description = "Método de pago. Basta con enviar su idMetodoPago")
    private MetodoPago metodoPago;

    @NotNull(message = "El subtotal es obligatorio")
    @DecimalMin(value = "0.00", message = "El subtotal no puede ser negativo")
    @Column(name = "subtotal", nullable = false, precision = 10, scale = 2)
    @Schema(example = "71.40")
    private BigDecimal subtotal;

    @NotNull(message = "El IVA es obligatorio")
    @DecimalMin(value = "0.00", message = "El IVA no puede ser negativo")
    @Column(name = "iva", nullable = false, precision = 10, scale = 2)
    @Schema(example = "11.42")
    private BigDecimal iva;

    @NotNull(message = "El total es obligatorio")
    @DecimalMin(value = "0.00", message = "El total no puede ser negativo")
    @Column(name = "total", nullable = false, precision = 10, scale = 2)
    @Schema(example = "82.82")
    private BigDecimal total;

    /** Si no se indica la fecha, se toma la del momento en que se guarda. */
    @PrePersist
    void asignarFecha() {
        if (fechaVenta == null) {
            fechaVenta = LocalDateTime.now();
        }
    }
}
