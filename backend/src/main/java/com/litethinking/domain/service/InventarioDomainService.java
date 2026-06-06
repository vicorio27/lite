package com.litethinking.domain.service;

import com.litethinking.domain.model.Inventario;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Stock;
import org.springframework.stereotype.Service;

@Service
public class InventarioDomainService {

    public Inventario crearInventario(Nit nitEmpresa, CodigoProducto productoCodigo, Stock stock) {
        return Inventario.builder()
                .nitEmpresa(nitEmpresa)
                .productoCodigo(productoCodigo)
                .stock(stock)
                .build();
    }

    public Inventario actualizarStock(Inventario inventario, Stock nuevoStock) {
        return Inventario.builder()
                .id(inventario.getId())
                .nitEmpresa(inventario.getNitEmpresa())
                .productoCodigo(inventario.getProductoCodigo())
                .stock(nuevoStock)
                .build();
    }
}
