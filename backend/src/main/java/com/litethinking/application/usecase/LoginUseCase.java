package com.litethinking.application.usecase;

import com.litethinking.application.dto.AuthRequestDto;
import com.litethinking.application.dto.AuthResponseDto;
import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.valueobjects.Email;
import com.litethinking.infrastructure.security.JwtTokenProvider;
import com.litethinking.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginUseCase {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthResponseDto execute(AuthRequestDto request) {
        Usuario usuario = usuarioRepository.findByCorreo(new Email(request.getCorreo()))
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));
        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new BadCredentialsException("Credenciales inválidas");
        }
        String token = jwtTokenProvider.generateToken(usuario);
        return AuthResponseDto.builder()
                .token(token)
                .tipo("Bearer")
                .correo(usuario.getCorreo().toString())
                .rol(usuario.getRol().getNombre().name())
                .expiracion(jwtTokenProvider.getExpirationTime())
                .build();
    }
}
