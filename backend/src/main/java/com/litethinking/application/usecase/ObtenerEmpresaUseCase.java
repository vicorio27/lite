package com.litethinking.application.usecase;

import com.litethinking.application.dto.EmpresaResponseDto;
import com.litethinking.application.mapper.EmpresaMapper;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObtenerEmpresaUseCase {

    private final EmpresaRepository empresaRepository;

    public EmpresaResponseDto execute(String nit) {
        return empresaRepository.findById(new Nit(nit))
                .map(EmpresaMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
    }
}
