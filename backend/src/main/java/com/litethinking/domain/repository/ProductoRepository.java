package com.litethinking.domain.repository;

import com.litethinking.domain.model.Producto;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository {
    Optional<Producto> findById(CodigoProducto codigo);
    List<Producto> findAll();
    List<Producto> findByEmpresaNit(Nit nit);
    Producto save(Producto producto);
    void deleteById(CodigoProducto codigo);
    boolean existsById(CodigoProducto codigo);
}
