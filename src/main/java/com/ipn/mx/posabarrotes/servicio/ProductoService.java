package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.ProductoDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Producto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/** Lógica de negocio de los productos. */
@Service
public class ProductoService extends CrudServicio<Producto, Integer> {

    private final ProductoDAO dao;

    public ProductoService(ProductoDAO dao) {
        super(dao, "el producto");
        this.dao = dao;
    }

    @Override
    protected void asignarId(Producto entidad, Integer id) {
        entidad.setIdProducto(id);
    }

    /** Productos que ya llegaron al nivel mínimo de existencias. */
    @Transactional(readOnly = true)
    public List<Producto> stockBajo() {
        return dao.buscarStockBajo();
    }
}
