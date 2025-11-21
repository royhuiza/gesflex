package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "TIPO_VEHICULO")
public class TipoVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIPO_VEHICULO")   // 👈 nombre REAL de la PK en la BD
    private Long idTipoVehiculo;        // el nombre del campo en Java da igual

    @Column(name = "NOMBRE")
    private String nombre;
}