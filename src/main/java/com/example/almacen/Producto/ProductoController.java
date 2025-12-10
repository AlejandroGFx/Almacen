package com.example.almacen.Producto;

import com.example.almacen.Exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/productos")
class ProductoController {
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    public ProductoController(ProductoRepository productoRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
    }

    @GetMapping()
    public ResponseEntity<Set<ProductoDTO>> getTodosLosProductos() {
        return ResponseEntity.status(HttpStatus.OK).body(productoMapper.toDtoSet(this.productoRepository.findAllBy()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> getProductoPorId(@PathVariable Long id) {
        var producto = this.productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        var productoDTO = this.productoMapper.toDto(producto);
        return ResponseEntity.status(HttpStatus.OK).body(productoDTO);
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        this.productoRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("el producto ha sido eliminado");
    }
}
