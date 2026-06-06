package com.litethinking.application.usecase;

import com.litethinking.application.dto.ProductoRequestDto;
import com.litethinking.application.dto.ProductoResponseDto;
import com.litethinking.application.mapper.ProductoMapper;
import com.litethinking.application.validator.ProductoValidator;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.repository.EmpresaRepository;
import com.litethinking.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CrearProductoUseCase {

    private final ProductoRepository productoRepository;
    private final EmpresaRepository empresaRepository;
    private final ProductoValidator productoValidator;

    public ProductoResponseDto execute(ProductoRequestDto dto) {
        productoValidator.validateForCreate(dto);
        Empresa empresa = empresaRepository.findById(new Nit(dto.getNitEmpresa()))
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
        Producto producto = ProductoMapper.toDomain(dto, empresa);
        Producto guardado = productoRepository.save(producto);
        return ProductoMapper.toResponseDto(guardado);
    }
}
