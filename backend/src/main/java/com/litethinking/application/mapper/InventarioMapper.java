package com.litethinking.application.mapper;

import com.litethinking.application.dto.InventarioRequestDto;
import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.domain.model.Inventario;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Stock;

public class InventarioMapper {

    public static Inventario toDomain(InventarioRequestDto dto) {
        return Inventario.builder()
                .nitEmpresa(new Nit(dto.getNitEmpresa()))
                .productoCodigo(new CodigoProducto(dto.getProductoCodigo()))
                .stock(new Stock(dto.getStock()))
                .build();
    }

    public static InventarioResponseDto toResponseDto(Inventario inventario, String nombreEmpresa, String nombreProducto) {
        return InventarioResponseDto.builder()
                .id(inventario.getId())
                .nitEmpresa(inventario.getNitEmpresa().toString())
                .nombreEmpresa(nombreEmpresa)
                .productoCodigo(inventario.getProductoCodigo().toString())
                .nombreProducto(nombreProducto)
                .stock(inventario.getStock().getValor())
                .build();
    }
}
