package com.litethinking.application.usecase;

import com.litethinking.application.dto.AuthRequestDto;
import com.litethinking.application.dto.AuthResponseDto;
import com.litethinking.domain.enums.RolNombre;
import com.litethinking.domain.model.Rol;
import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.repository.UsuarioRepository;
import com.litethinking.domain.valueobjects.Email;
import com.litethinking.infrastructure.security.JwtTokenProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginUseCaseTest {

    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtTokenProvider jwtTokenProvider;
    @InjectMocks
    private LoginUseCase loginUseCase;

    @Test
    void execute_withValidCredentials_returnsToken() {
        AuthRequestDto request = new AuthRequestDto("admin@litethinking.com", "Admin123*");
        Usuario usuario = Usuario.builder()
                .id(1L)
                .correo(new Email("admin@litethinking.com"))
                .password("encoded")
                .rol(Rol.builder().id(1L).nombre(RolNombre.ADMIN).build())
                .build();
        when(usuarioRepository.findByCorreo(any(Email.class))).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("Admin123*", "encoded")).thenReturn(true);
        when(jwtTokenProvider.generateToken(usuario)).thenReturn("jwt-token");
        when(jwtTokenProvider.getExpirationTime()).thenReturn(3600000L);

        AuthResponseDto response = loginUseCase.execute(request);

        assertNotNull(response);
        assertEquals("jwt-token", response.getToken());
        verify(usuarioRepository).findByCorreo(any(Email.class));
    }

    @Test
    void execute_withInvalidCredentials_throwsException() {
        AuthRequestDto request = new AuthRequestDto("bad@litethinking.com", "wrong");
        when(usuarioRepository.findByCorreo(any(Email.class))).thenReturn(Optional.empty());
        assertThrows(BadCredentialsException.class, () -> loginUseCase.execute(request));
    }
}
