package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "ACCESO")
public class Acceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDACCESO")
    private Long id;

    @Column(name = "NOMBRE_ACCESO", nullable = false, length = 50)
    private String nombreAcceso;

    @ManyToMany(mappedBy = "accesos")
    @Builder.Default
    private Set<Rol> roles = new HashSet<>();
}
