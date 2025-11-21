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
@Table(name = "ROL")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDROL")
    private Long id;

    @Column(name = "NOMBRE_ROL", nullable = false, length = 50)
    private String nombreRol;

    // lado inverso de USUARIO_ROL
    @ManyToMany(mappedBy = "roles")
    @Builder.Default
    private Set<Usuario> usuarios = new HashSet<>();

    // ROL_ACCESO (tabla intermedia)
    @ManyToMany
    @JoinTable(
            name = "ROL_ACCESO",
            joinColumns = @JoinColumn(name = "IDROL"),
            inverseJoinColumns = @JoinColumn(name = "IDACCESO")
    )
    @Builder.Default
    private Set<Acceso> accesos = new HashSet<>();
}
