package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.*;
import com.litethinking.domain.repository.OrdenRepository;
import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Precio;
import com.litethinking.infrastructure.persistence.entity.*;
import com.litethinking.infrastructure.persistence.repository.OrdenJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OrdenRepositoryAdapter implements OrdenRepository {

    private final OrdenJpaRepository ordenJpaRepository;

    @Override
    public Optional<Orden> findById(Long id) {
        return ordenJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Orden> findAll() {
        return ordenJpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Orden save(Orden orden) {
        OrdenEntity entity = OrdenEntity.builder()
                .id(orden.getId())
                .cliente(ClienteEntity.builder().id(orden.getCliente().getId()).build())
                .fecha(orden.getFecha())
                .total(orden.getTotal())
                .build();
        List<OrdenDetalleEntity> detalles = new ArrayList<>();
        for (OrdenDetalle d : orden.getDetalles()) {
            detalles.add(OrdenDetalleEntity.builder()
                    .orden(entity)
                    .producto(ProductoEntity.builder().codigo(d.getProducto().getCodigo().toString()).build())
                    .cantidad(d.getCantidad())
                    .precioUnitario(d.getPrecioUnitario())
                    .build());
        }
        entity.setDetalles(detalles);
        OrdenEntity guardado = ordenJpaRepository.save(entity);
        return toDomain(guardado);
    }

    @Override
    public void deleteById(Long id) {
        ordenJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return ordenJpaRepository.existsById(id);
    }

    private Orden toDomain(OrdenEntity e) {
        List<OrdenDetalle> detalles = new ArrayList<>();
        if (e.getDetalles() != null) {
            for (OrdenDetalleEntity d : e.getDetalles()) {
                detalles.add(OrdenDetalle.builder()
                        .id(d.getId())
                        .producto(Producto.builder()
                                .codigo(new CodigoProducto(d.getProducto().getCodigo()))
                                .nombre(d.getProducto().getNombre())
                                .caracteristicas(d.getProducto().getCaracteristicas())
                                .precioCop(new Precio(d.getProducto().getPrecioCop()))
                                .precioUsd(new Precio(d.getProducto().getPrecioUsd()))
                                .precioEur(new Precio(d.getProducto().getPrecioEur()))
                                .empresa(Empresa.builder()
                                        .nit(new Nit(d.getProducto().getEmpresa().getNit()))
                                        .nombre(d.getProducto().getEmpresa().getNombre())
                                        .build())
                                .build())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .build());
            }
        }
        return Orden.builder()
                .id(e.getId())
                .cliente(Cliente.builder()
                        .id(e.getCliente().getId())
                        .nombre(e.getCliente().getNombre())
                        .email(e.getCliente().getEmail())
                        .build())
                .fecha(e.getFecha())
                .total(e.getTotal())
                .detalles(detalles)
                .build();
    }
}
