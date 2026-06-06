package com.litethinking.application.usecase;

import com.litethinking.application.dto.ProductoRequestDto;
import com.litethinking.application.dto.ProductoResponseDto;
import com.litethinking.application.mapper.ProductoMapper;
import com.litethinking.application.validator.ProductoValidator;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Precio;
import com.litethinking.domain.repository.EmpresaRepository;
import com.litethinking.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActualizarProductoUseCase {

    private final ProductoRepository productoRepository;
    private final EmpresaRepository empresaRepository;
    private final ProductoValidator productoValidator;

    public ProductoResponseDto execute(String codigo, ProductoRequestDto dto) {
        productoValidator.validateForUpdate(codigo, dto);
        if (!productoRepository.existsById(new CodigoProducto(codigo))) {
            throw new RuntimeException("Producto no encontrado");
        }
        Empresa empresa = empresaRepository.findById(new Nit(dto.getNitEmpresa()))
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
        Producto actualizado = Producto.builder()
                .codigo(new CodigoProducto(dto.getCodigo()))
                .nombre(dto.getNombre())
                .caracteristicas(dto.getCaracteristicas())
                .precioCop(new Precio(dto.getPrecioCop()))
                .precioUsd(new Precio(dto.getPrecioUsd()))
                .precioEur(new Precio(dto.getPrecioEur()))
                .empresa(empresa)
                .build();
        Producto guardado = productoRepository.save(actualizado);
        return ProductoMapper.toResponseDto(guardado);
    }
}
