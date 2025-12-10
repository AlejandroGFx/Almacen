package com.example.almacen.Producto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductoDTO(
        @NotNull
        Long id,
        @NotNull
        @NotBlank
        String nombre,
        @NotNull
        double precio,
        long stock
) {
}
