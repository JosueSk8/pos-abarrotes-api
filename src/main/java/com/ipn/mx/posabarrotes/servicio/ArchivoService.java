package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.dto.ArchivoInfo;
import com.ipn.mx.posabarrotes.excepciones.RecursoNoEncontradoException;
import com.ipn.mx.posabarrotes.modelo.dao.ArchivoDAO;
import com.ipn.mx.posabarrotes.modelo.dao.ProductoDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Archivo;
import com.ipn.mx.posabarrotes.modelo.entidades.Producto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/** Subida, consulta, descarga y eliminación de archivos guardados en la base de datos. */
@Service
public class ArchivoService {

    private final ArchivoDAO archivoDAO;
    private final ProductoDAO productoDAO;

    public ArchivoService(ArchivoDAO archivoDAO, ProductoDAO productoDAO) {
        this.archivoDAO = archivoDAO;
        this.productoDAO = productoDAO;
    }

    @Transactional
    public ArchivoInfo subir(MultipartFile archivo, Integer idProducto) {
        if (archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException("El archivo es obligatorio y no puede estar vacío");
        }

        Producto producto = null;
        if (idProducto != null) {
            producto = productoDAO.findById(idProducto)
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el producto con id " + idProducto));
        }

        Archivo nuevo = new Archivo();
        nuevo.setNombreOriginal(archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "archivo");
        nuevo.setTipoContenido(archivo.getContentType());
        nuevo.setTamanoBytes(archivo.getSize());
        nuevo.setFechaSubida(LocalDateTime.now());
        nuevo.setProducto(producto);
        try {
            nuevo.setContenido(archivo.getBytes());
        } catch (IOException e) {
            throw new IllegalArgumentException("No se pudo leer el archivo recibido");
        }

        Archivo guardado = archivoDAO.save(nuevo);
        return new ArchivoInfo(guardado.getIdArchivo(), guardado.getNombreOriginal(), guardado.getTipoContenido(),
                guardado.getTamanoBytes(), guardado.getFechaSubida(), idProducto);
    }

    @Transactional(readOnly = true)
    public List<ArchivoInfo> listar(Integer idProducto) {
        return idProducto == null ? archivoDAO.listarInfo() : archivoDAO.listarInfoPorProducto(idProducto);
    }

    @Transactional(readOnly = true)
    public ArchivoInfo obtenerInfo(Integer id) {
        return archivoDAO.buscarInfo(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el archivo con id " + id));
    }

    @Transactional(readOnly = true)
    public Archivo obtenerContenido(Integer id) {
        return archivoDAO.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el archivo con id " + id));
    }

    @Transactional
    public void eliminar(Integer id) {
        if (!archivoDAO.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el archivo con id " + id);
        }
        archivoDAO.deleteById(id);
    }
}
