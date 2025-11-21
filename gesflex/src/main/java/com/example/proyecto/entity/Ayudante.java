package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "AYUDANTE")
public class Ayudante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDAYUDANTE")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDPERSONA")
    private Persona persona;

    @Column(name = "ACTIVO", columnDefinition = "CHAR(1)")
    private String activo; // 'A' o 'I'
}
