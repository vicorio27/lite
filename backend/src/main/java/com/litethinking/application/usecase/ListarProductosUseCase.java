package com.litethinking.application.usecase;

import com.litethinking.application.dto.ProductoResponseDto;
import com.litethinking.application.mapper.ProductoMapper;
import com.litethinking.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarProductosUseCase {

    private final ProductoRepository productoRepository;

    public List<ProductoResponseDto> execute() {
        return productoRepository.findAll().stream()
                .map(ProductoMapper::toResponseDto)
                .toList();
    }
}
