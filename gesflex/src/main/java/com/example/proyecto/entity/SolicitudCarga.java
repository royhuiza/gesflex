package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "SOLICITUD_CARGA")
public class SolicitudCarga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDSOLICITUD_CARGA")
    private Long idSolicitudCarga;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDSOLICITUD", nullable = false)
    private Solicitud solicitud;

    @Column(name = "DIRECCION_TIENDA")
    private String direccionTienda;

    @Column(name = "CAPACIDAD", precision = 10, scale = 2)
    private BigDecimal capacidad;

    @Column(name = "VENTANA_INICIO")
    private LocalDateTime ventanaInicio;

    @Column(name = "VENTANA_FIN")
    private LocalDateTime ventanaFin;

    @Column(name = "FECHA_ENTREGA")
    private LocalDate fechaEntrega;

    @Column(name = "DOCUMENTOS_ADJUNTOS")
    private String documentosAdjuntos;
}
