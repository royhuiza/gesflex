package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "SOLICITUD_VEHICULO")
public class SolicitudVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDSOLICITUD_VEHICULO")   // <-- nombre real de la columna en Oracle
    private Long idSolicitudVehiculo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDSOLICITUD", nullable = false)  // FK a la tabla SOLICITUD
    private Solicitud solicitud;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDVEHICULO", nullable = false)   // FK a la tabla VEHICULO
    private Vehiculo vehiculo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDCHOFER")   // <-- el nombre REAL de la columna en la tabla
    private Chofer chofer;


    @Column(name = "ESTADO_VEHICULO_SOL")
    private String estadoVehiculoSol;

    @Column(name = "FECHA_ASIGNACION")
    private LocalDate fechaAsignacion;
}