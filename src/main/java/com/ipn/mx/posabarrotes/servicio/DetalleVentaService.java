package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.DetalleVentaDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.DetalleVenta;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/** Lógica de negocio de los detalles de venta. */
@Service
public class DetalleVentaService extends CrudServicio<DetalleVenta, Integer> {

    private final DetalleVentaDAO dao;

    public DetalleVentaService(DetalleVentaDAO dao) {
        super(dao, "el detalle de venta");
        this.dao = dao;
    }

    @Override
    protected void asignarId(DetalleVenta entidad, Integer id) {
        entidad.setIdDetalle(id);
    }

    /** Renglones de una venta. */
    @Transactional(readOnly = true)
    public List<DetalleVenta> listarPorVenta(Integer idVenta) {
        return dao.findByVentaIdVenta(idVenta);
    }
}
