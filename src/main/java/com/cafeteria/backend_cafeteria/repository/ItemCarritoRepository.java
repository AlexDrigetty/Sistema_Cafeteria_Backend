package com.cafeteria.backend_cafeteria.repository;

import com.cafeteria.backend_cafeteria.entity.ItemCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemCarritoRepository extends JpaRepository<ItemCarrito, Long> {
}
