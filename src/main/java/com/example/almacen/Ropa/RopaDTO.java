package com.example.almacen.Ropa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RopaDTO(
        Long id,
        @NotNull @NotBlank
        String nombre,
        @NotNull
        double precio,
        Long stock,
        Genero genero,
        Talla talla,
        Tela tela
) {
}
