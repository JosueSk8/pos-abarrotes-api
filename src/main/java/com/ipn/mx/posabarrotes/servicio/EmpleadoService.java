package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.EmpleadoDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Empleado;
import org.springframework.stereotype.Service;

/** Lógica de negocio de los empleados. */
@Service
public class EmpleadoService extends CrudServicio<Empleado, Integer> {

    public EmpleadoService(EmpleadoDAO dao) {
        super(dao, "el empleado");
    }

    @Override
    protected void asignarId(Empleado entidad, Integer id) {
        entidad.setIdEmpleado(id);
    }
}
