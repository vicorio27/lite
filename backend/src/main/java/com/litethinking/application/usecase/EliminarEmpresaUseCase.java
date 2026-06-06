package com.litethinking.application.usecase;

import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EliminarEmpresaUseCase {

    private final EmpresaRepository empresaRepository;

    public void execute(String nit) {
        if (!empresaRepository.existsById(new Nit(nit))) {
            throw new RuntimeException("Empresa no encontrada");
        }
        empresaRepository.deleteById(new Nit(nit));
    }
}
