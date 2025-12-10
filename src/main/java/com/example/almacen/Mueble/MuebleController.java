package com.example.almacen.Mueble;

import com.example.almacen.Exceptions.ResourceNotFoundException;
import com.example.almacen.Producto.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/productos/muebles")
class MuebleController {
    private final MuebleRepository muebleRepository;
    private final MuebleMapper muebleMapper;

    public MuebleController( MuebleRepository muebleRepository, MuebleMapper muebleMapper) {
        this.muebleRepository = muebleRepository;
        this.muebleMapper = muebleMapper;
    }

    @GetMapping("")
    public ResponseEntity<Set<MuebleDTO>> getMuebles() {
        Set<Mueble> set = this.muebleRepository.findAllBy();
        return ResponseEntity.status(HttpStatus.OK).body((muebleMapper.toDtoSet(set)));
    }

    @PostMapping("")
    public ResponseEntity<MuebleDTO> addMueble(@RequestBody MuebleDTO muebleDTO) {
        var mueble = this.muebleMapper.toEntity(muebleDTO);
        this.muebleRepository.save(mueble);
        return ResponseEntity.status(HttpStatus.OK).body(muebleMapper.toDto(mueble));

    }

    @PutMapping("/{id}")
    public ResponseEntity<MuebleDTO> put(@PathVariable Long id, @RequestBody MuebleDTO muebleDTOconDatosActualizados) {
        var productoAModificar = this.muebleRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("El mueble no fue encontrado")
        );
        var saved = this.muebleMapper.toEntity(muebleDTOconDatosActualizados);
        return ResponseEntity.status(HttpStatus.OK).body(muebleDTOconDatosActualizados);
    }
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMueble(@PathVariable Long id) {
        this.muebleRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("El mueble ha sido eliminado...");
    }
}
