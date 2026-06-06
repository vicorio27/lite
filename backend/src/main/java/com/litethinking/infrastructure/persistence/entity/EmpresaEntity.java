package com.litethinking.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "empresas")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaEntity {
    @Id
    @Column(length = 20)
    private String nit;
    @Column(nullable = false, length = 150)
    private String nombre;
    @Column(length = 200)
    private String direccion;
    @Column(length = 30)
    private String telefono;
}
