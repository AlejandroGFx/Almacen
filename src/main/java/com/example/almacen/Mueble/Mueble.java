package com.example.almacen.Mueble;


import com.example.almacen.Producto.Producto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Mueble extends Producto {

    @Column(nullable = false)
    Long largo;
    @Column(nullable = false)
    Long ancho;
    @Column(nullable = false)
    Long altura;

    public Long getLargo() {
        return largo;
    }

    public void setLargo(Long largo) {
        this.largo = largo;
    }

    public Long getAltura() {
        return altura;
    }

    public void setAltura(Long altura) {
        this.altura = altura;
    }

    public Long getAncho() {
        return ancho;
    }

    public void setAncho(Long ancho) {
        this.ancho = ancho;
    }
}

