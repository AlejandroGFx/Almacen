package com.example.almacen.Producto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
     Set<Producto> findAllBy();
}
