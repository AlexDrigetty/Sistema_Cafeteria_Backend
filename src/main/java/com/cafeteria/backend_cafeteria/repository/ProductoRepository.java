package com.cafeteria.backend_cafeteria.repository;

import com.cafeteria.backend_cafeteria.entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @Query("SELECT p FROM Producto p WHERE" +
            "(:search IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%'))) AND " +
            "(:categoriaId IS NULL OR p.categoria.id = :categoriaId)")
    Page<Producto> buscarProductos(
            @Param("search") String search,
            @Param("categoriaId") Long categoriaId,
            Pageable pageable
    );
}
