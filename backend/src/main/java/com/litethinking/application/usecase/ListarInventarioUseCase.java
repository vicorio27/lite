package com.litethinking.application.usecase;

import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.application.mapper.InventarioMapper;
import com.litethinking.domain.model.Inventario;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.repository.InventarioRepository;
import com.litethinking.domain.repository.ProductoRepository;
import com.litethinking.domain.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarInventarioUseCase {

    private final InventarioRepository inventarioRepository;
    private final ProductoRepository productoRepository;
    private final EmpresaRepository empresaRepository;

    public List<InventarioResponseDto> execute() {
        return inventarioRepository.findAll().stream()
                .map(i -> {
                    String nombreEmpresa = empresaRepository.findById(i.getNitEmpresa())
                            .map(Empresa::getNombre).orElse("");
                    String nombreProducto = productoRepository.findById(i.getProductoCodigo())
                            .map(Producto::getNombre).orElse("");
                    return InventarioMapper.toResponseDto(i, nombreEmpresa, nombreProducto);
                })
                .toList();
    }
}
