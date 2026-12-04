package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.excepciones.RecursoNoEncontradoException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Operaciones CRUD que comparten todas las entidades.
 * Cada servicio concreto solo indica cómo asignar el id a su entidad.
 */
public abstract class CrudServicio<T, ID> {

    protected final JpaRepository<T, ID> repositorio;
    private final String etiqueta;

    protected CrudServicio(JpaRepository<T, ID> repositorio, String etiqueta) {
        this.repositorio = repositorio;
        this.etiqueta = etiqueta;
    }

    @Transactional(readOnly = true)
    public List<T> listar() {
        return repositorio.findAll();
    }

    @Transactional(readOnly = true)
    public T obtener(ID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró " + etiqueta + " con id " + id));
    }

    @Transactional
    public T crear(T entidad) {
        asignarId(entidad, null); // un registro nuevo nunca debe traer id
        T guardado = repositorio.save(entidad);
        repositorio.flush();
        return guardado;
    }

    @Transactional
    public T actualizar(ID id, T entidad) {
        obtener(id); // lanza 404 si no existe
        asignarId(entidad, id);
        T guardado = repositorio.save(entidad);
        repositorio.flush();
        return guardado;
    }

    @Transactional
    public void eliminar(ID id) {
        obtener(id);
        repositorio.deleteById(id);
        repositorio.flush(); // si hay registros relacionados, el error se detecta aquí
    }

    protected abstract void asignarId(T entidad, ID id);
}
