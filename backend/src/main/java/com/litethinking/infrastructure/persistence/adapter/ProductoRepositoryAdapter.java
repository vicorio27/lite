package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.model.Producto;
import com.litethinking.domain.repository.ProductoRepository;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Precio;
import com.litethinking.infrastructure.persistence.entity.ProductoEntity;
import com.litethinking.infrastructure.persistence.repository.ProductoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductoRepositoryAdapter implements ProductoRepository {

    private final ProductoJpaRepository productoJpaRepository;

    @Override
    public Optional<Producto> findById(CodigoProducto codigo) {
        return productoJpaRepository.findById(codigo.toString())
                .map(this::toDomain);
    }

    @Override
    public List<Producto> findAll() {
        return productoJpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public List<Producto> findByEmpresaNit(Nit nit) {
        return productoJpaRepository.findByEmpresaNit(nit.toString()).stream().map(this::toDomain).toList();
    }

    @Override
    public Producto save(Producto producto) {
        ProductoEntity entity = ProductoEntity.builder()
                .codigo(producto.getCodigo().toString())
                .nombre(producto.getNombre())
                .caracteristicas(producto.getCaracteristicas())
                .precioCop(producto.getPrecioCop().getValor())
                .precioUsd(producto.getPrecioUsd().getValor())
                .precioEur(producto.getPrecioEur().getValor())
                .empresa(com.litethinking.infrastructure.persistence.entity.EmpresaEntity.builder()
                        .nit(producto.getEmpresa().getNit().toString())
                        .build())
                .build();
        ProductoEntity guardado = productoJpaRepository.save(entity);
        return toDomain(guardado);
    }

    @Override
    public void deleteById(CodigoProducto codigo) {
        productoJpaRepository.deleteById(codigo.toString());
    }

    @Override
    public boolean existsById(CodigoProducto codigo) {
        return productoJpaRepository.existsById(codigo.toString());
    }

    private Producto toDomain(ProductoEntity e) {
        return Producto.builder()
                .codigo(new CodigoProducto(e.getCodigo()))
                .nombre(e.getNombre())
                .caracteristicas(e.getCaracteristicas())
                .precioCop(new Precio(e.getPrecioCop()))
                .precioUsd(new Precio(e.getPrecioUsd()))
                .precioEur(new Precio(e.getPrecioEur()))
                .empresa(Empresa.builder()
                        .nit(new Nit(e.getEmpresa().getNit()))
                        .nombre(e.getEmpresa().getNombre())
                        .direccion(e.getEmpresa().getDireccion())
                        .telefono(e.getEmpresa().getTelefono())
                        .build())
                .build();
    }
}
