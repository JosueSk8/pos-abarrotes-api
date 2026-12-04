package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaDAO extends JpaRepository<Venta, Integer> {
}
