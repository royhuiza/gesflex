package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "SOLICITUD")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDSOLICITUD")   // 👈 Asegúrate que sea así en la BD
    private Long id;

    @Column(name = "CODIGO_SOLICITUD", unique = true)
    private String codigoSolicitud;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDEMPRESA")   // 👈 IDEmpresa en la tabla
    private Empresa empresa;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDALMACEN")   // 👈 NO ALMACEN_ID, sino IDALMACEN
    private Almacen almacen;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDUSUARIO_CREACION") // o IDUSUARIO, mira el nombre real en la BD
    private Usuario usuarioCreacion;

    @Column(name = "FECHA_SOLICITUD")
    private LocalDate fechaSolicitud;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDESTADO_SOLICITUD") // ajusta al nombre real de la BD
    private EstadoSolicitud estadoSolicitud;

    @Column(name = "OBSERVACIONES")
    private String observaciones;
}
