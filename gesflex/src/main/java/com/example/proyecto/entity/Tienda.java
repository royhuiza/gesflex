package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "TIENDA")
public class Tienda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIENDA")   // 👈 nombre REAL de la columna en la BD
    private Long id;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "RUC")
    private String ruc;

    @Column(name = "DIRECCION")
    private String direccion;

    @Column(name = "TELEFONO")
    private String telefono;
}