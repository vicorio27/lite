package com.litethinking.application.validator;

import com.litethinking.application.dto.ProductoRequestDto;
import com.litethinking.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductoValidator {

    private final ProductoRepository productoRepository;

    public void validateForCreate(ProductoRequestDto dto) {
        if (productoRepository.existsById(new com.litethinking.domain.valueobjects.CodigoProducto(dto.getCodigo()))) {
            throw new IllegalArgumentException("Ya existe un producto con el código proporcionado");
        }
    }

    public void validateForUpdate(String codigo, ProductoRequestDto dto) {
        if (!codigo.equals(dto.getCodigo()) && productoRepository.existsById(new com.litethinking.domain.valueobjects.CodigoProducto(dto.getCodigo()))) {
            throw new IllegalArgumentException("Ya existe un producto con el código proporcionado");
        }
    }
}
