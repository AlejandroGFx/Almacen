package com.example.almacen.Mueble;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

interface MuebleRepository extends JpaRepository<Mueble, Long> {
    public Set<Mueble> findAllBy();
}
