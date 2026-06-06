package com.litethinking.domain.repository;

import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.valueobjects.Nit;

import java.util.List;
import java.util.Optional;

public interface EmpresaRepository {
    Optional<Empresa> findById(Nit nit);
    List<Empresa> findAll();
    Empresa save(Empresa empresa);
    void deleteById(Nit nit);
    boolean existsById(Nit nit);
}
