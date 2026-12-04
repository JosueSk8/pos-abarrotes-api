package com.ipn.mx.posabarrotes.modelo.entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.math.BigDecimal;

/** Artículo que la tienda ofrece a la venta, con su control de inventario. */
@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Identificador generado por la base de datos", example = "1")
    private Integer idProducto;

    @NotBlank(message = "El código de barras es obligatorio")
    @Size(max = 20)
    @Column(name = "codigo_barras", nullable = false, length = 20, unique = true)
    @Schema(description = "Código de barras (único)", example = "7501000000066")
    private String codigoBarras;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    @Column(name = "nombre", nullable = false, length = 100)
    @Schema(description = "Nombre del producto", example = "Azúcar Estándar 1kg")
    private String nombre;

    @Size(max = 200)
    @Column(name = "descripcion", length = 200)
    @Schema(description = "Descripción del producto", example = "Azúcar estándar, bolsa de 1 kg")
    private String descripcion;

    @NotNull(message = "El precio de compra es obligatorio")
    @DecimalMin(value = "0.00", message = "El precio de compra no puede ser negativo")
    @Column(name = "precio_compra", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Precio al que compra la tienda", example = "21.00")
    private BigDecimal precioCompra;

    @NotNull(message = "El precio de venta es obligatorio")
    @DecimalMin(value = "0.00", message = "El precio de venta no puede ser negativo")
    @Column(name = "precio_venta", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Precio al público", example = "27.50")
    private BigDecimal precioVenta;

    @NotBlank(message = "La unidad de medida es obligatoria")
    @Size(max = 20)
    @Column(name = "unidad_medida", nullable = false, length = 20)
    @Schema(description = "Unidad de medida", example = "pieza", defaultValue = "pieza")
    private String unidadMedida = "pieza";

    @NotNull
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(name = "stock_actual", nullable = false)
    @Schema(description = "Existencias actuales", example = "40", defaultValue = "0")
    private Integer stockActual = 0;

    @NotNull
    @Min(value = 0, message = "El stock mínimo no puede ser negativo")
    @Column(name = "stock_minimo", nullable = false)
    @Schema(description = "Nivel mínimo antes de reabastecer", example = "10", defaultValue = "5")
    private Integer stockMinimo = 5;

    @NotNull(message = "La categoría es obligatoria")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_categoria", nullable = false)
    @Schema(description = "Categoría del producto (basta con enviar su idCategoria)")
    private Categoria categoria;

    @NotNull(message = "El proveedor es obligatorio")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_proveedor", nullable = false)
    @Schema(description = "Proveedor del producto (basta con enviar su idProveedor)")
    private Proveedor proveedor;
}
