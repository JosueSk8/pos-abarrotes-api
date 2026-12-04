package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

/** Forma en que un cliente puede pagar una venta. */
@Entity
@Table(name = "metodos_pago")
@Getter
@Setter
@NoArgsConstructor
public class MetodoPago implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_metodo_pago")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idMetodoPago;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 30)
    @Column(name = "nombre", nullable = false, length = 30, unique = true)
    @Schema(description = "Nombre del método de pago", example = "Efectivo")
    private String nombre;

    @Size(max = 150)
    @Column(name = "descripcion", length = 150)
    @Schema(description = "Descripción", example = "Pago realizado con dinero en efectivo")
    private String descripcion;
}
