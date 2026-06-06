package com.litethinking.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoEntity {
    @Id
    @Column(length = 20)
    private String codigo;
    @Column(nullable = false, length = 150)
    private String nombre;
    @Column(columnDefinition = "TEXT")
    private String caracteristicas;
    @Column(name = "precio_cop", precision = 15, scale = 2)
    private BigDecimal precioCop;
    @Column(name = "precio_usd", precision = 15, scale = 2)
    private BigDecimal precioUsd;
    @Column(name = "precio_eur", precision = 15, scale = 2)
    private BigDecimal precioEur;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nit_empresa")
    private EmpresaEntity empresa;
}
