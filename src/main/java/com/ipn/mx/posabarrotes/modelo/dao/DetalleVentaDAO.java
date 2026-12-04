package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetalleVentaDAO extends JpaRepository<DetalleVenta, Integer> {

    /** Renglones que pertenecen a una venta. */
    List<DetalleVenta> findByVentaIdVenta(Integer idVenta);
}
