package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "ALMACEN")
public class Almacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDALMACEN")   // 👈 COINCIDE CON LA BD
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDEMPRESA")   // 👈 IDEmpresa en la tabla
    private Empresa empresa;

    @Column(name = "NOMBRE", length = 150, nullable = false)
    private String nombre;

    @Column(name = "PUERTA_CARGA", length = 50)
    private String puertaCarga;

    @Column(name = "CONTACTO_NOMBRE", length = 100)
    private String contactoNombre;

    @Column(name = "CONTACTO_TELEFONO", length = 15)
    private String contactoTelefono;

    @Column(name = "DIRECCION", length = 200)
    private String direccion;
}
