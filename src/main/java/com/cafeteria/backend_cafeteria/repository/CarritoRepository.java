package com.cafeteria.backend_cafeteria.repository;

import com.cafeteria.backend_cafeteria.entity.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Long> {
}
