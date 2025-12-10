package com.example.almacen.Usuario;

import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;

interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsUsuarioByEmail(@Email String email);

    Usuario findByEmailAndPassword(@Email String email, String password);
}
