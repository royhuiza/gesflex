package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "EMPRESA")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEMPRESA")   // 👈 COINCIDE CON LA BD
    private Long id;

    @Column(name = "RUC", nullable = false, length = 11, unique = true)
    private String ruc;

    @Column(name = "RAZONSOCIAL", nullable = false, length = 150)
    private String razonSocial;

    @Column(name = "DIRECCION", length = 200)
    private String direccion;

    @Column(name = "TELEFONO", length = 15)
    private String telefono;

    @Column(name = "REPRESENTANTE_LEGAL", length = 150)
    private String representanteLegal;
}
