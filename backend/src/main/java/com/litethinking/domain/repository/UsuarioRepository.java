package com.litethinking.domain.repository;

import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.valueobjects.Email;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> findById(Long id);
    Optional<Usuario> findByCorreo(Email correo);
    List<Usuario> findAll();
    Usuario save(Usuario usuario);
    void deleteById(Long id);
    boolean existsByCorreo(Email correo);
    boolean existsById(Long id);
}
