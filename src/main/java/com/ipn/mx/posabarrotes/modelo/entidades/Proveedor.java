package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

/** Empresa que surte productos a la tienda. */
@Entity
@Table(name = "proveedores")
@Getter
@Setter
@NoArgsConstructor
public class Proveedor implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idProveedor;

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(max = 100)
    @Column(name = "nombre_empresa", nullable = false, length = 100)
    @Schema(description = "Nombre de la empresa", example = "Distribuidora La Central")
    private String nombreEmpresa;

    @Size(max = 80)
    @Column(name = "nombre_contacto", length = 80)
    @Schema(description = "Persona de contacto", example = "Juan Pérez")
    private String nombreContacto;

    @Size(max = 15)
    @Column(name = "telefono", length = 15)
    @Schema(description = "Teléfono", example = "5512345678")
    private String telefono;

    @Email(message = "El correo no tiene un formato válido")
    @Size(max = 100)
    @Column(name = "correo", length = 100)
    @Schema(description = "Correo electrónico", example = "contacto@lacentral.com")
    private String correo;

    @Size(max = 150)
    @Column(name = "direccion", length = 150)
    @Schema(description = "Dirección", example = "Av. Reforma 100, CDMX")
    private String direccion;
}
