package com.litethinking.application.usecase;

import com.litethinking.application.dto.EmpresaRequestDto;
import com.litethinking.application.dto.EmpresaResponseDto;
import com.litethinking.application.mapper.EmpresaMapper;
import com.litethinking.application.validator.EmpresaValidator;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CrearEmpresaUseCase {

    private final EmpresaRepository empresaRepository;
    private final EmpresaValidator empresaValidator;

    public EmpresaResponseDto execute(EmpresaRequestDto dto) {
        empresaValidator.validateForCreate(dto);
        Empresa empresa = EmpresaMapper.toDomain(dto);
        Empresa guardada = empresaRepository.save(empresa);
        return EmpresaMapper.toResponseDto(guardada);
    }
}
