package com.litethinking.application.usecase;

import com.litethinking.application.dto.ProductoResponseDto;
import com.litethinking.application.mapper.ProductoMapper;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObtenerProductoUseCase {

    private final ProductoRepository productoRepository;

    public ProductoResponseDto execute(String codigo) {
        return productoRepository.findById(new CodigoProducto(codigo))
                .map(ProductoMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }
}
