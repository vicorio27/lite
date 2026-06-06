package com.litethinking.infrastructure.security;

import com.litethinking.domain.enums.RolNombre;
import com.litethinking.domain.model.Rol;
import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.valueobjects.Email;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtTokenProviderTest {

    private JwtTokenProvider jwtTokenProvider;

    @BeforeEach
    void setUp() {
        jwtTokenProvider = new JwtTokenProvider();
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtSecret", "dGhpcyBpcyBhIHNlY3JldCBrZXkgZm9yIHRlc3Rpbmc=");
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtExpiration", 3600000L);
    }

    @Test
    void generateToken_andValidate_returnsValid() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .correo(new Email("test@litethinking.com"))
                .rol(Rol.builder().id(1L).nombre(RolNombre.ADMIN).build())
                .build();
        String token = jwtTokenProvider.generateToken(usuario);
        assertNotNull(token);
        assertTrue(jwtTokenProvider.validateToken(token));
        assertEquals("test@litethinking.com", jwtTokenProvider.getUsernameFromToken(token));
    }
}
