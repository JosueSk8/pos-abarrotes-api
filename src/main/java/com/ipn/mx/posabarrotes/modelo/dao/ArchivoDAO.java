package com.ipn.mx.posabarrotes.modelo.dao;

import com.ipn.mx.posabarrotes.dto.ArchivoInfo;
import com.ipn.mx.posabarrotes.modelo.entidades.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ArchivoDAO extends JpaRepository<Archivo, Integer> {

    // Consultas que NO traen el contenido binario, solo los datos del archivo
    @Query("select new com.ipn.mx.posabarrotes.dto.ArchivoInfo(a.idArchivo, a.nombreOriginal, a.tipoContenido, "
            + "a.tamanoBytes, a.fechaSubida, p.idProducto) "
            + "from Archivo a left join a.producto p order by a.idArchivo desc")
    List<ArchivoInfo> listarInfo();

    @Query("select new com.ipn.mx.posabarrotes.dto.ArchivoInfo(a.idArchivo, a.nombreOriginal, a.tipoContenido, "
            + "a.tamanoBytes, a.fechaSubida, p.idProducto) "
            + "from Archivo a left join a.producto p where p.idProducto = :idProducto order by a.idArchivo desc")
    List<ArchivoInfo> listarInfoPorProducto(@Param("idProducto") Integer idProducto);

    @Query("select new com.ipn.mx.posabarrotes.dto.ArchivoInfo(a.idArchivo, a.nombreOriginal, a.tipoContenido, "
            + "a.tamanoBytes, a.fechaSubida, p.idProducto) "
            + "from Archivo a left join a.producto p where a.idArchivo = :id")
    Optional<ArchivoInfo> buscarInfo(@Param("id") Integer id);
}
