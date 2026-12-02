package com.jaba.gianni.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jaba.gianni.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}