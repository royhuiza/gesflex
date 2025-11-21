package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "NOTIFICACION_DESTINO")
public class NotificacionDestino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDNOTIFICACION_DESTINO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDNOTIFICACION")
    private Notificacion notificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDUSUARIO")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDCHOFER")
    private Chofer chofer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDAYUDANTE")
    private Ayudante ayudante;

    @Column(name = "ESTADO_LECTURA", length = 20)
    private String estadoLectura; // PENDIENTE, LEIDO, etc.

    @Column(name = "FECHA_LECTURA")
    private LocalDate fechaLectura;
}
