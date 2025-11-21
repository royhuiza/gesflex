package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "VEHICULO")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDVEHICULO")
    private Long id;

    // RELACIÓN CON EMPRESA (IDEmpresa)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "IDESTADO_VEHICULO")
    private EstadoVehiculo estadoVehiculo;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "IDEMPRESA")
    private Empresa empresa;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "IDTIPO_VEHICULO")
    private TipoVehiculo tipoVehiculo;


    // CAMPOS PROPIOS DEL VEHÍCULO
    @Column(name = "MARCA", length = 50)
    private String marca;

    @Column(name = "PLACA", nullable = false, length = 15, unique = true)
    private String placa;

    @Column(name = "MODELO", length = 50)
    private String modelo;

    @Column(name = "CAPACIDAD_KG", precision = 10, scale = 2)
    private BigDecimal capacidadKg;

    @Column(name = "CAPACIDAD_M3", precision = 10, scale = 2)
    private BigDecimal capacidadM3;
}
