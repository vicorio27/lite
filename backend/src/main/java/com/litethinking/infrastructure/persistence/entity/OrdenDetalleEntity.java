package com.litethinking.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "orden_detalle")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenDetalleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_id")
    private OrdenEntity orden;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_codigo")
    private ProductoEntity producto;
    private Integer cantidad;
    @Column(name = "precio_unitario", precision = 15, scale = 2)
    private BigDecimal precioUnitario;
}
