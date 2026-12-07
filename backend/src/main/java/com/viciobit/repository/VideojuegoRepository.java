package com.viciobit.repository;

import com.viciobit.model.Videojuego;
import com.viciobit.model.Plataforma;
import com.viciobit.model.OrdenVideojuego;
import com.viciobit.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {

    //Buscar un videojuego por SKU sin distinguir mayusculas y minusculas
    Videojuego findBySkuIgnoreCase(String sku);

    //Obtener videojuegos activos y destacados
    List<Videojuego> findByActivoTrueAndDestacadoTrue();

    //Obtener videojuegos activos de un genero
    List<Videojuego> findByActivoTrueAndGeneroId(Long generoId);

    //Obtener videojuegos activos con stock bajo, ordenados por stock
    List<Videojuego> findByActivoTrueAndStockLessThanEqualOrderByStockAsc(Integer umbral);

    //Comprobar si existen videojuegos asociados a un genero
    boolean existsByGeneroId(Long generoId);

    //Filtrar y ordenar videojuegos activos segun los criterios recibidos. CASE WHEN en vez de sort()
    @Query("SELECT v FROM Videojuego v WHERE v.activo = true " +
            "AND (:generoId IS NULL OR v.genero.id = :generoId) " +
            "AND (:q IS NULL OR v.nombre LIKE :q OR v.descripcion LIKE :q) " +
            "AND (:precioMin IS NULL OR v.precio >= :precioMin) " +
            "AND (:precioMax IS NULL OR v.precio <= :precioMax) " +
            "AND (:soloDisponibles = false OR v.stock > 0) " +
            "AND (:plataforma IS NULL OR v.plataforma = :plataforma) " +
            "ORDER BY " +
            "CASE WHEN :orden = com.viciobit.model.OrdenVideojuego.NOMBRE AND :direccion = com.viciobit.model.Direccion.ASC THEN v.nombre END ASC, " +
            "CASE WHEN :orden = com.viciobit.model.OrdenVideojuego.NOMBRE AND :direccion = com.viciobit.model.Direccion.DESC THEN v.nombre END DESC, " +
            "CASE WHEN :orden = com.viciobit.model.OrdenVideojuego.PRECIO AND :direccion = com.viciobit.model.Direccion.ASC THEN v.precio END ASC, " +
            "CASE WHEN :orden = com.viciobit.model.OrdenVideojuego.PRECIO AND :direccion = com.viciobit.model.Direccion.DESC THEN v.precio END DESC, " +
            "CASE WHEN :orden = com.viciobit.model.OrdenVideojuego.NOVEDAD AND :direccion = com.viciobit.model.Direccion.ASC THEN v.fechaAlta END ASC, " +
            "CASE WHEN :orden = com.viciobit.model.OrdenVideojuego.NOVEDAD AND :direccion = com.viciobit.model.Direccion.DESC THEN v.fechaAlta END DESC")
    List<Videojuego> filtrarVideojuegos(
            @Param("generoId") Long generoId,
            @Param("q") String q,
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax,
            @Param("soloDisponibles") boolean soloDisponibles,
            @Param("plataforma") Plataforma plataforma,
            @Param("orden") OrdenVideojuego orden,
            @Param("direccion") Direccion direccion);

    //Obtener todos los videojuegos activos. Para conservar metodo listarActivos() que hay en la V1
    List<Videojuego> findByActivoTrue();
}