package com.example.almacen.Ropa;


import com.example.almacen.Producto.Producto;
import jakarta.persistence.*;

@Entity
public class Ropa extends Producto {

    @Column
    @Enumerated(EnumType.STRING)
    private Talla talla;

    @Column
    @Enumerated(EnumType.STRING)
    private  Tela tela;

    @Column
    @Enumerated(EnumType.STRING)
    private Genero genero;

    public Talla getTalla() {
        return talla;
    }

    public void setTalla(Talla talla) {
        this.talla = talla;
    }

    public Tela getTela() {
        return tela;
    }

    public void setTela(Tela tela) {
        this.tela = tela;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
