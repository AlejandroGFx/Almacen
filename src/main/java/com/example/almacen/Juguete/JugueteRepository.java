package com.example.almacen.Juguete;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

interface JugueteRepository extends JpaRepository<Juguete, Long> {
    public Set<Juguete> findAllBy();
}
