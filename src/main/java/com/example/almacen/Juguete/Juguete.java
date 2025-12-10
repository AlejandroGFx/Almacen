package com.example.almacen.Juguete;

import com.example.almacen.Producto.Producto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Juguete extends Producto {

    @Column(nullable = false)
    Long edadMinimaDeRestriccion;

    public Long getEdadMinimaDeRestriccion() {
        return edadMinimaDeRestriccion;
    }

    public void setEdadMinimaDeRestriccion(Long edadMinimaDeRestriccion) {
        this.edadMinimaDeRestriccion = edadMinimaDeRestriccion;
    }
}
