package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.repository.EmpresaRepository;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.infrastructure.persistence.entity.EmpresaEntity;
import com.litethinking.infrastructure.persistence.repository.EmpresaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class EmpresaRepositoryAdapter implements EmpresaRepository {

    private final EmpresaJpaRepository empresaJpaRepository;

    @Override
    public Optional<Empresa> findById(Nit nit) {
        return empresaJpaRepository.findById(nit.toString())
                .map(e -> Empresa.builder()
                        .nit(new Nit(e.getNit()))
                        .nombre(e.getNombre())
                        .direccion(e.getDireccion())
                        .telefono(e.getTelefono())
                        .build());
    }

    @Override
    public List<Empresa> findAll() {
        return empresaJpaRepository.findAll().stream()
                .map(e -> Empresa.builder()
                        .nit(new Nit(e.getNit()))
                        .nombre(e.getNombre())
                        .direccion(e.getDireccion())
                        .telefono(e.getTelefono())
                        .build())
                .toList();
    }

    @Override
    public Empresa save(Empresa empresa) {
        EmpresaEntity entity = EmpresaEntity.builder()
                .nit(empresa.getNit().toString())
                .nombre(empresa.getNombre())
                .direccion(empresa.getDireccion())
                .telefono(empresa.getTelefono())
                .build();
        EmpresaEntity guardado = empresaJpaRepository.save(entity);
        return Empresa.builder()
                .nit(new Nit(guardado.getNit()))
                .nombre(guardado.getNombre())
                .direccion(guardado.getDireccion())
                .telefono(guardado.getTelefono())
                .build();
    }

    @Override
    public void deleteById(Nit nit) {
        empresaJpaRepository.deleteById(nit.toString());
    }

    @Override
    public boolean existsById(Nit nit) {
        return empresaJpaRepository.existsById(nit.toString());
    }
}
