package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.Rol;
import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.repository.UsuarioRepository;
import com.litethinking.domain.valueobjects.Email;
import com.litethinking.infrastructure.persistence.entity.UsuarioEntity;
import com.litethinking.infrastructure.persistence.repository.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarioJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Usuario> findByCorreo(Email correo) {
        return usuarioJpaRepository.findByCorreo(correo.toString()).map(this::toDomain);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioJpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Usuario save(Usuario usuario) {
        UsuarioEntity entity = UsuarioEntity.builder()
                .id(usuario.getId())
                .correo(usuario.getCorreo().toString())
                .password(usuario.getPassword())
                .rol(com.litethinking.infrastructure.persistence.entity.RolEntity.builder()
                        .id(usuario.getRol().getId())
                        .nombre(usuario.getRol().getNombre())
                        .build())
                .build();
        UsuarioEntity guardado = usuarioJpaRepository.save(entity);
        return toDomain(guardado);
    }

    @Override
    public void deleteById(Long id) {
        usuarioJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByCorreo(Email correo) {
        return usuarioJpaRepository.existsByCorreo(correo.toString());
    }

    @Override
    public boolean existsById(Long id) {
        return usuarioJpaRepository.existsById(id);
    }

    private Usuario toDomain(UsuarioEntity e) {
        return Usuario.builder()
                .id(e.getId())
                .correo(new Email(e.getCorreo()))
                .password(e.getPassword())
                .rol(Rol.builder().id(e.getRol().getId()).nombre(e.getRol().getNombre()).build())
                .build();
    }
}
