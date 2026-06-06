package com.litethinking.application.usecase;

import com.litethinking.application.dto.OrdenRequestDto;
import com.litethinking.application.dto.OrdenResponseDto;
import com.litethinking.application.mapper.OrdenMapper;
import com.litethinking.domain.model.Cliente;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.model.Orden;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.repository.ClienteRepository;
import com.litethinking.domain.repository.ProductoRepository;
import com.litethinking.domain.repository.OrdenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CrearOrdenUseCase {

    private final OrdenRepository ordenRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public OrdenResponseDto execute(OrdenRequestDto dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        List<Producto> productos = new ArrayList<>();
        for (var det : dto.getDetalles()) {
            Producto p = productoRepository.findById(new CodigoProducto(det.getProductoCodigo()))
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + det.getProductoCodigo()));
            productos.add(p);
        }
        Orden orden = OrdenMapper.toDomain(dto, cliente, productos);
        Orden guardada = ordenRepository.save(orden);
        return OrdenMapper.toResponseDto(guardada);
    }
}
