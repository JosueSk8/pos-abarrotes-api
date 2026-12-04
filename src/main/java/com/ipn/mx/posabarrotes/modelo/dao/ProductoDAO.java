package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProductoDAO extends JpaRepository<Producto, Integer> {

    /** Productos cuyas existencias ya llegaron al nivel mínimo. */
    @Query("select p from Producto p where p.stockActual <= p.stockMinimo order by p.nombre")
    List<Producto> buscarStockBajo();
}
