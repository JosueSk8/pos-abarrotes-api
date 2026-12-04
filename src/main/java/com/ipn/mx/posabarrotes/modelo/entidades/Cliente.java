package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

/** Persona que compra de manera frecuente en la tienda. */
@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
public class Cliente implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idCliente;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50)
    @Column(name = "nombre", nullable = false, length = 50)
    @Schema(description = "Nombre", example = "María")
    private String nombre;

    @Size(max = 50)
    @Column(name = "apellido", length = 50)
    @Schema(description = "Apellidos", example = "Hernández López")
    private String apellido;

    @Size(max = 15)
    @Column(name = "telefono", length = 15)
    @Schema(description = "Teléfono", example = "5511122233")
    private String telefono;

    @Email(message = "El correo no tiene un formato válido")
    @Size(max = 100)
    @Column(name = "correo", length = 100)
    @Schema(description = "Correo al que se envía el ticket de compra", example = "maria.hl@gmail.com")
    private String correo;

    @Size(max = 150)
    @Column(name = "direccion", length = 150)
    @Schema(description = "Dirección", example = "Calle Morelos 12")
    private String direccion;
}
