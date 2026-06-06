package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.Inventario;
import com.litethinking.domain.repository.InventarioRepository;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Stock;
import com.litethinking.infrastructure.persistence.entity.InventarioEntity;
import com.litethinking.infrastructure.persistence.repository.InventarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class InventarioRepositoryAdapter implements InventarioRepository {

    private final InventarioJpaRepository inventarioJpaRepository;

    @Override
    public Optional<Inventario> findById(Long id) {
        return inventarioJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Inventario> findAll() {
        return inventarioJpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public List<Inventario> findByEmpresaNit(Nit nit) {
        return inventarioJpaRepository.findByEmpresaNit(nit.toString()).stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Inventario> findByEmpresaNitAndProductoCodigo(Nit nit, CodigoProducto codigo) {
        return inventarioJpaRepository.findByEmpresaNitAndProductoCodigo(nit.toString(), codigo.toString())
                .map(this::toDomain);
    }

    @Override
    public Inventario save(Inventario inventario) {
        InventarioEntity entity = InventarioEntity.builder()
                .id(inventario.getId())
                .empresa(com.litethinking.infrastructure.persistence.entity.EmpresaEntity.builder()
                        .nit(inventario.getNitEmpresa().toString())
                        .build())
                .producto(com.litethinking.infrastructure.persistence.entity.ProductoEntity.builder()
                        .codigo(inventario.getProductoCodigo().toString())
                        .build())
                .stock(inventario.getStock().getValor())
                .build();
        InventarioEntity guardado = inventarioJpaRepository.save(entity);
        return toDomain(guardado);
    }

    @Override
    public void deleteById(Long id) {
        inventarioJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return inventarioJpaRepository.existsById(id);
    }

    private Inventario toDomain(InventarioEntity e) {
        return Inventario.builder()
                .id(e.getId())
                .nitEmpresa(new Nit(e.getEmpresa().getNit()))
                .productoCodigo(new CodigoProducto(e.getProducto().getCodigo()))
                .stock(new Stock(e.getStock()))
                .build();
    }
}
