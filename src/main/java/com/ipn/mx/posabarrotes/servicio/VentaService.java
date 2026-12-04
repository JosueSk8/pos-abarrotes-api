package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.VentaDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Venta;
import org.springframework.stereotype.Service;

/** Lógica de negocio de las ventas. */
@Service
public class VentaService extends CrudServicio<Venta, Integer> {

    public VentaService(VentaDAO dao) {
        super(dao, "la venta");
    }

    @Override
    protected void asignarId(Venta entidad, Integer id) {
        entidad.setIdVenta(id);
    }
}
