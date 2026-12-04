package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.modelo.dao.ClienteDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Cliente;
import org.springframework.stereotype.Service;

/** Lógica de negocio de los clientes. */
@Service
public class ClienteService extends CrudServicio<Cliente, Integer> {

    public ClienteService(ClienteDAO dao) {
        super(dao, "el cliente");
    }

    @Override
    protected void asignarId(Cliente entidad, Integer id) {
        entidad.setIdCliente(id);
    }
}
