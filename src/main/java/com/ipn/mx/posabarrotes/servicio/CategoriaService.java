package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.CategoriaDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Categoria;
import org.springframework.stereotype.Service;

/** Lógica de negocio de las categorías. */
@Service
public class CategoriaService extends CrudServicio<Categoria, Integer> {

    public CategoriaService(CategoriaDAO dao) {
        super(dao, "la categoría");
    }

    @Override
    protected void asignarId(Categoria entidad, Integer id) {
        entidad.setIdCategoria(id);
    }
}
