package com.litethinking.application.mapper;

import com.litethinking.application.dto.OrdenDetalleRequestDto;
import com.litethinking.application.dto.OrdenDetalleResponseDto;
import com.litethinking.application.dto.OrdenRequestDto;
import com.litethinking.application.dto.OrdenResponseDto;
import com.litethinking.domain.model.Cliente;
import com.litethinking.domain.model.Orden;
import com.litethinking.domain.model.OrdenDetalle;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.valueobjects.CodigoProducto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrdenMapper {

    public static Orden toDomain(OrdenRequestDto dto, Cliente cliente, List<Producto> productos) {
        List<OrdenDetalle> detalles = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < dto.getDetalles().size(); i++) {
            OrdenDetalleRequestDto d = dto.getDetalles().get(i);
            Producto p = productos.get(i);
            BigDecimal subtotal = d.getPrecioUnitario().multiply(BigDecimal.valueOf(d.getCantidad()));
            total = total.add(subtotal);
            detalles.add(OrdenDetalle.builder()
                    .producto(p)
                    .cantidad(d.getCantidad())
                    .precioUnitario(d.getPrecioUnitario())
                    .build());
        }
        return Orden.builder()
                .cliente(cliente)
                .fecha(LocalDateTime.now())
                .total(total)
                .detalles(detalles)
                .build();
    }

    public static OrdenResponseDto toResponseDto(Orden orden) {
        List<OrdenDetalleResponseDto> detallesDto = new ArrayList<>();
        if (orden.getDetalles() != null) {
            for (OrdenDetalle d : orden.getDetalles()) {
                detallesDto.add(OrdenDetalleResponseDto.builder()
                        .productoCodigo(d.getProducto().getCodigo().toString())
                        .nombreProducto(d.getProducto().getNombre())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .subtotal(d.getPrecioUnitario().multiply(BigDecimal.valueOf(d.getCantidad())))
                        .build());
            }
        }
        return OrdenResponseDto.builder()
                .id(orden.getId())
                .clienteId(orden.getCliente().getId())
                .nombreCliente(orden.getCliente().getNombre())
                .fecha(orden.getFecha())
                .total(orden.getTotal())
                .detalles(detallesDto)
                .build();
    }
}
