package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "CHOFER")
public class Chofer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCHOFER")   // 👈 COINCIDE CON LA BD
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDPERSONA")   // FK a PERSONA.IDPERSONA
    private Persona persona;

    @Column(name = "LICENCIA", nullable = false, length = 20)
    private String licencia;

    @Column(name = "CATEGORIA", length = 10)
    private String categoria;

    @Column(name = "ACTIVO", columnDefinition = "CHAR(1)")
    private String activo;   // 'A' / 'I'
}
