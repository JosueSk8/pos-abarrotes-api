package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Persona que trabaja en la tienda y registra las ventas. */
@Entity
@Table(name = "empleados")
@Getter
@Setter
@NoArgsConstructor
public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idEmpleado;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50)
    @Column(name = "nombre", nullable = false, length = 50)
    @Schema(description = "Nombre", example = "Lucía")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 50)
    @Column(name = "apellido", nullable = false, length = 50)
    @Schema(description = "Apellidos", example = "Ramírez Ortiz")
    private String apellido;

    @NotBlank(message = "El puesto es obligatorio")
    @Size(max = 40)
    @Column(name = "puesto", nullable = false, length = 40)
    @Schema(description = "Puesto", example = "Cajera")
    private String puesto;

    @Size(max = 15)
    @Column(name = "telefono", length = 15)
    @Schema(description = "Teléfono", example = "5555566677")
    private String telefono;

    @Column(name = "fecha_contratacion")
    @Schema(description = "Fecha de contratación (AAAA-MM-DD)", example = "2023-06-01")
    private LocalDate fechaContratacion;

    @DecimalMin(value = "0.00", message = "El salario no puede ser negativo")
    @Column(name = "salario", precision = 10, scale = 2)
    @Schema(description = "Salario mensual", example = "6800.00")
    private BigDecimal salario;
}
