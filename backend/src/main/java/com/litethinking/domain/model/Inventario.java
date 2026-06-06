package com.litethinking.domain.model;

import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Nit;
import com.litethinking.domain.valueobjects.Stock;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inventario {
    private Long id;
    private Nit nitEmpresa;
    private CodigoProducto productoCodigo;
    private Stock stock;
}
