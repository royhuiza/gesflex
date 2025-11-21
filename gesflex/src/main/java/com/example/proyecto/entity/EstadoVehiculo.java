package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "ESTADO_VEHICULO")
public class EstadoVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDESTADO_VEHICULO")   // 👈 COINCIDE CON LA BD
    private Long id;

    @Column(name = "DESCRIPCION")
    private String descripcion;
}
