package com.example.almacen.Juguete;

import com.example.almacen.Exceptions.ResourceNotFoundException;
import com.example.almacen.Producto.ProductoDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.nio.file.ReadOnlyFileSystemException;
import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/productos/juguetes")
class JugueteController {
    private final JugueteRepository jugueteRepository;
    private final JugueteMapper jugueteMapper;

    public JugueteController(JugueteRepository jugueteRepository, JugueteMapper jugueteMapper) {
        this.jugueteRepository = jugueteRepository;
        this.jugueteMapper = jugueteMapper;
    }

    @GetMapping("")
    public ResponseEntity<Set<JugueteDTO>> getTodosLosJuguetes() {
        Set<Juguete> todosLosJuguetes = this.jugueteRepository.findAllBy();
        Set<JugueteDTO> jugueteDTOS = this.jugueteMapper.toDtoSet(todosLosJuguetes);
        return ResponseEntity.status(HttpStatus.OK).body(jugueteDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JugueteDTO> getJuguete(@PathVariable Long id) {

        var jugueteEncontrado = jugueteRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Juguete no encontrado")
        );
        var jugueteEncontradoDTO = jugueteMapper.toDto(jugueteEncontrado);
        return ResponseEntity.status(HttpStatus.OK).body(jugueteEncontradoDTO);
    }

    @PostMapping
    public ResponseEntity<JugueteDTO> addJuguete(@RequestBody JugueteDTO jugueteDTOACrear) {
        var jugueteACrear = jugueteMapper.toEntity(jugueteDTOACrear);
        var saved = jugueteRepository.save(jugueteACrear);
        var savedDto = jugueteMapper.toDto(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJuguete(@PathVariable Long id) {
        this.jugueteRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Juguete eliminado");
    }
}
