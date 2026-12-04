package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoDAO extends JpaRepository<Empleado, Integer> {
}
