package com.litethinking.application.usecase;

import com.litethinking.application.dto.EmpresaRequestDto;
import com.litethinking.application.dto.EmpresaResponseDto;
import com.litethinking.application.mapper.EmpresaMapper;
import com.litethinking.application.validator.EmpresaValidator;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActualizarEmpresaUseCase {

    private final EmpresaRepository empresaRepository;
    private final EmpresaValidator empresaValidator;

    public EmpresaResponseDto execute(String nit, EmpresaRequestDto dto) {
        empresaValidator.validateForUpdate(nit, dto);
        Empresa empresa = empresaRepository.findById(new Nit(nit))
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
        Empresa actualizada = Empresa.builder()
                .nit(new Nit(dto.getNit()))
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .telefono(dto.getTelefono())
                .build();
        Empresa guardada = empresaRepository.save(actualizada);
        return EmpresaMapper.toResponseDto(guardada);
    }
}
