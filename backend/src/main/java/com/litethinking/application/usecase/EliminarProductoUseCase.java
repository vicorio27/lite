package com.litethinking.application.usecase;

import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EliminarProductoUseCase {

    private final ProductoRepository productoRepository;

    public void execute(String codigo) {
        if (!productoRepository.existsById(new CodigoProducto(codigo))) {
            throw new RuntimeException("Producto no encontrado");
        }
        productoRepository.deleteById(new CodigoProducto(codigo));
    }
}
