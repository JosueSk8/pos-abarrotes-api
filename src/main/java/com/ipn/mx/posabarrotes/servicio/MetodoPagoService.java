package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.MetodoPagoDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.MetodoPago;
import org.springframework.stereotype.Service;

/** Lógica de negocio de los métodos de pago. */
@Service
public class MetodoPagoService extends CrudServicio<MetodoPago, Integer> {

    public MetodoPagoService(MetodoPagoDAO dao) {
        super(dao, "el método de pago");
    }

    @Override
    protected void asignarId(MetodoPago entidad, Integer id) {
        entidad.setIdMetodoPago(id);
    }
}
