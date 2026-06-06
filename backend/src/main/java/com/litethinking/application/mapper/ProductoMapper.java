package com.litethinking.application.mapper;

import com.litethinking.application.dto.ProductoRequestDto;
import com.litethinking.application.dto.ProductoResponseDto;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Precio;

public class ProductoMapper {

    public static Producto toDomain(ProductoRequestDto dto, Empresa empresa) {
        return Producto.builder()
                .codigo(new CodigoProducto(dto.getCodigo()))
                .nombre(dto.getNombre())
                .caracteristicas(dto.getCaracteristicas())
                .precioCop(new Precio(dto.getPrecioCop()))
                .precioUsd(new Precio(dto.getPrecioUsd()))
                .precioEur(new Precio(dto.getPrecioEur()))
                .empresa(empresa)
                .build();
    }

    public static ProductoResponseDto toResponseDto(Producto producto) {
        return ProductoResponseDto.builder()
                .codigo(producto.getCodigo().toString())
                .nombre(producto.getNombre())
                .caracteristicas(producto.getCaracteristicas())
                .precioCop(producto.getPrecioCop().getValor())
                .precioUsd(producto.getPrecioUsd().getValor())
                .precioEur(producto.getPrecioEur().getValor())
                .nitEmpresa(producto.getEmpresa().getNit().toString())
                .nombreEmpresa(producto.getEmpresa().getNombre())
                .build();
    }
}
