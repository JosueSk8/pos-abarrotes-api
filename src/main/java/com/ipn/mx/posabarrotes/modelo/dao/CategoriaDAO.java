package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.modelo.entidades.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaDAO extends JpaRepository<Categoria, Integer> {
}
