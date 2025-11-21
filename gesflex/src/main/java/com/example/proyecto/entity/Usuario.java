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
@Table(name = "USUARIO")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDUSUARIO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDPERSONA")
    private Persona persona;

    @Column(name = "CONTRASENA", nullable = false, length = 200)
    private String contrasena;

    @Column(name = "ESTADO", columnDefinition = "CHAR(1)")
    private String estado;  // 'A' / 'I'

    // USUARIO_ROL (tabla intermedia)
    @ManyToMany
    @JoinTable(
            name = "USUARIO_ROL",
            joinColumns = @JoinColumn(name = "IDUSUARIO"),
            inverseJoinColumns = @JoinColumn(name = "IDROL")
    )
    @Builder.Default
    private Set<Rol> roles = new HashSet<>();
}
