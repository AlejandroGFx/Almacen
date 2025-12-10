package com.example.almacen.Usuario;

import com.example.almacen.Seguridad.JwtService;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/")
class AuthenticationController {
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    public AuthenticationController(UsuarioRepository usuarioRepository, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
    }

    @PostMapping("/registro")
    public ResponseEntity<String> register(@RequestBody PeticionDeRegistroDTO peticionDeRegistroDTO) {
        if (this.usuarioRepository.existsUsuarioByEmail(peticionDeRegistroDTO.email())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("El usuario ya existe");
        } else {
            Usuario usuario = new Usuario();
            usuario.setEmail(peticionDeRegistroDTO.email());
            usuario.setPassword(peticionDeRegistroDTO.password());
            usuario.setNombre(peticionDeRegistroDTO.nombre());
            usuario.setApellidos(peticionDeRegistroDTO.apellidos());
            this.usuarioRepository.save(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body("Usuario creado con éxito, ahora inicie sesión");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<RespuestaDeLogin> login(@RequestBody PeticionDeLoginDTO peticionDeLoginDTO) {
        if (this.usuarioRepository.existsUsuarioByEmail(peticionDeLoginDTO.email())) {
            var usuario = this.usuarioRepository.findByEmailAndPassword(peticionDeLoginDTO.email(), peticionDeLoginDTO.password());
            var respuesta = new RespuestaDeLogin(jwtService.generateToken(usuario), jwtService.getExpirationMs());
            return ResponseEntity.status(201).body(respuesta);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }


    }
}
