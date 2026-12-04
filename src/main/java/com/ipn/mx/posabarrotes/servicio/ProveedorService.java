package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.ProveedorDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Proveedor;
import org.springframework.stereotype.Service;

/** Lógica de negocio de los proveedores. */
@Service
public class ProveedorService extends CrudServicio<Proveedor, Integer> {

    public ProveedorService(ProveedorDAO dao) {
        super(dao, "el proveedor");
    }

    @Override
    protected void asignarId(Proveedor entidad, Integer id) {
        entidad.setIdProveedor(id);
    }
}
