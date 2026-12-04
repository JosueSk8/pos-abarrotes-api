package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MetodoPagoDAO extends JpaRepository<MetodoPago, Integer> {
}
