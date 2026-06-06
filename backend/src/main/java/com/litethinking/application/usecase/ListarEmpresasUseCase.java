package com.litethinking.application.usecase;

import com.litethinking.application.dto.EmpresaResponseDto;
import com.litethinking.application.mapper.EmpresaMapper;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarEmpresasUseCase {

    private final EmpresaRepository empresaRepository;

    public List<EmpresaResponseDto> execute() {
        return empresaRepository.findAll().stream()
                .map(EmpresaMapper::toResponseDto)
                .toList();
    }
}
