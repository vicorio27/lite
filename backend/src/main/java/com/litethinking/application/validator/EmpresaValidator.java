package com.litethinking.application.validator;

import com.litethinking.application.dto.EmpresaRequestDto;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmpresaValidator {

    private final EmpresaRepository empresaRepository;

    public void validateForCreate(EmpresaRequestDto dto) {
        if (empresaRepository.existsById(new com.litethinking.domain.valueobjects.Nit(dto.getNit()))) {
            throw new IllegalArgumentException("Ya existe una empresa con el NIT proporcionado");
        }
    }

    public void validateForUpdate(String nit, EmpresaRequestDto dto) {
        if (!nit.equals(dto.getNit()) && empresaRepository.existsById(new com.litethinking.domain.valueobjects.Nit(dto.getNit()))) {
            throw new IllegalArgumentException("Ya existe una empresa con el NIT proporcionado");
        }
    }
}
