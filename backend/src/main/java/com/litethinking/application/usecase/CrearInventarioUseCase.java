package com.litethinking.application.usecase;

import com.litethinking.application.dto.InventarioRequestDto;
import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.application.mapper.InventarioMapper;
import com.litethinking.domain.model.Inventario;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.repository.InventarioRepository;
import com.litethinking.domain.repository.ProductoRepository;
import com.litethinking.domain.repository.EmpresaRepository;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CrearInventarioUseCase {

    private final InventarioRepository inventarioRepository;
    private final ProductoRepository productoRepository;
    private final EmpresaRepository empresaRepository;

    public InventarioResponseDto execute(InventarioRequestDto dto) {
        if (!empresaRepository.existsById(new Nit(dto.getNitEmpresa()))) {
            throw new RuntimeException("Empresa no encontrada");
        }
        if (!productoRepository.existsById(new CodigoProducto(dto.getProductoCodigo()))) {
            throw new RuntimeException("Producto no encontrado");
        }
        Inventario inventario = InventarioMapper.toDomain(dto);
        Inventario guardado = inventarioRepository.save(inventario);
        String nombreEmpresa = empresaRepository.findById(guardado.getNitEmpresa())
                .map(Empresa::getNombre).orElse("");
        String nombreProducto = productoRepository.findById(guardado.getProductoCodigo())
                .map(Producto::getNombre).orElse("");
        return InventarioMapper.toResponseDto(guardado, nombreEmpresa, nombreProducto);
    }
}
