package com.litethinking.application.usecase;

import com.litethinking.application.dto.EmpresaRequestDto;
import com.litethinking.application.dto.EmpresaResponseDto;
import com.litethinking.application.validator.EmpresaValidator;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.repository.EmpresaRepository;
import com.litethinking.domain.valueobjects.Nit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CrearEmpresaUseCaseTest {

    @Mock
    private EmpresaRepository empresaRepository;
    @Mock
    private EmpresaValidator empresaValidator;
    @InjectMocks
    private CrearEmpresaUseCase crearEmpresaUseCase;

    @Test
    void execute_withValidDto_returnsResponse() {
        EmpresaRequestDto dto = EmpresaRequestDto.builder()
                .nit("123456789")
                .nombre("Empresa Test")
                .direccion("Calle 1")
                .telefono("123")
                .build();
        Empresa empresa = Empresa.builder()
                .nit(new Nit("123456789"))
                .nombre("Empresa Test")
                .direccion("Calle 1")
                .telefono("123")
                .build();
        when(empresaRepository.save(any(Empresa.class))).thenReturn(empresa);
        doNothing().when(empresaValidator).validateForCreate(dto);

        EmpresaResponseDto response = crearEmpresaUseCase.execute(dto);

        assertNotNull(response);
        assertEquals("123456789", response.getNit());
        assertEquals("Empresa Test", response.getNombre());
    }
}
