package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorDAO extends JpaRepository<Proveedor, Integer> {
}
