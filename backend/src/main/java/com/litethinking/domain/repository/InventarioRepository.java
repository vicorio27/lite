package com.litethinking.domain.repository;

import com.litethinking.domain.model.Inventario;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;

import java.util.List;
import java.util.Optional;

public interface InventarioRepository {
    Optional<Inventario> findById(Long id);
    List<Inventario> findAll();
    List<Inventario> findByEmpresaNit(Nit nit);
    Optional<Inventario> findByEmpresaNitAndProductoCodigo(Nit nit, CodigoProducto codigo);
    Inventario save(Inventario inventario);
    void deleteById(Long id);
    boolean existsById(Long id);
}
