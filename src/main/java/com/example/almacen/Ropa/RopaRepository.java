package com.example.almacen.Ropa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Set;

public interface RopaRepository extends JpaRepository<Ropa, Long> {
    public ArrayList<Ropa> findAllBy();
    public Boolean existsRopaByNombre(String nombre);
}
