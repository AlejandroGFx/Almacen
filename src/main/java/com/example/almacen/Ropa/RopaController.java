package com.example.almacen.Ropa;

import com.example.almacen.Exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/productos/ropa")
class RopaController {
    private final RopaRepository ropaRepository;
    private final RopaMapper ropaMapper;

    RopaController(RopaRepository ropaRepository, RopaMapper ropaMapper) {
        this.ropaRepository = ropaRepository;
        this.ropaMapper = ropaMapper;
    }

    @GetMapping
    @PostFilter("filterObject.genero")
    ArrayList<Ropa> getTodaLaRopa() {
        return this.ropaRepository.findAllBy();

    }
    @GetMapping("/{id}")
    public ResponseEntity<RopaDTO> getRopaEspecifica(@PathVariable Long id) {
        Ropa ropaABuscar = this.ropaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ropa con id:" + id + " no encontrada"));
        var ropaABuscarDTO = this.ropaMapper.toRopaDTO(ropaABuscar);
        return ResponseEntity.status(HttpStatus.OK).body(ropaABuscarDTO);
    }
    @PostMapping("")
    public ResponseEntity<RopaDTO> addRopa(@RequestBody RopaDTO ropaDTO) {
        if (this.ropaRepository.existsRopaByNombre(ropaDTO.nombre())) {
            throw new ResourceNotFoundException("Ropa con nombre:" + ropaDTO.nombre() + " ya existe");
        } else {
            Ropa ropaToSave = this.ropaMapper.toEntity(ropaDTO);
            var dtoSaved = this.ropaMapper.toRopaDTO(this.ropaRepository.save(ropaToSave));
            return ResponseEntity.status(HttpStatus.CREATED).body(dtoSaved);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RopaDTO> updateRopa(@RequestBody RopaDTO ropaDTO, @PathVariable Long id) {
        if (!this.ropaRepository.existsRopaByNombre(ropaDTO.nombre())) {
            throw new ResourceNotFoundException("Ropa con nombre:" + ropaDTO.nombre() + " no encontrada");
        } else{
            Ropa ropaUpdated = this.ropaMapper.toEntity(ropaDTO);
            this.ropaRepository.save(ropaUpdated);
            return ResponseEntity.status(HttpStatus.OK).body(this.ropaMapper.toRopaDTO(ropaUpdated));
        }
    }
    @PreAuthorize("hasAuthority('PUESTO_ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRopa(@PathVariable Long id) {
        this.ropaRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Ropa con id:" + id +" eliminada");
    }
}
