package com.ejemplo.productos.repository;

import com.ejemplo.productos.model.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByActivoTrue();

    @Query("SELECT p FROM Producto p WHERE "
            + "LOWER(p.nombre) LIKE LOWER(CONCAT('%', :t, '%'))")
    List<Producto> buscarPorTermino(@Param("t") String termino);
}
