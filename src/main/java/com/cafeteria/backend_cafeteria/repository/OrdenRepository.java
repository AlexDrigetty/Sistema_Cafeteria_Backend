package com.cafeteria.backend_cafeteria.repository;

import com.cafeteria.backend_cafeteria.entity.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Long> {
}
