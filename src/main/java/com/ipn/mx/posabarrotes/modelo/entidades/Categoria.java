package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

/** Categoría que clasifica a los productos de la tienda. */
@Entity
@Table(name = "categorias")
@Getter
@Setter
@NoArgsConstructor
public class Categoria implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idCategoria;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre admite máximo 50 caracteres")
    @Column(name = "nombre", nullable = false, length = 50, unique = true)
    @Schema(description = "Nombre de la categoría", example = "Lácteos")
    private String nombre;

    @Size(max = 150, message = "La descripción admite máximo 150 caracteres")
    @Column(name = "descripcion", length = 150)
    @Schema(description = "Descripción de la categoría", example = "Leche, queso, yogur")
    private String descripcion;
}
