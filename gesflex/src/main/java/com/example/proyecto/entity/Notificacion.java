package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "NOTIFICACION")
public class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDNOTIFICACION")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDSOLICITUD")
    private Solicitud solicitud;

    @Column(name = "FECHA_ENVIO")
    private LocalDate fechaEnvio;

    @Column(name = "MENSAJE", length = 500)
    private String mensaje;

    @Column(name = "TIPO_DESTINO", length = 20)
    private String tipoDestino; // CHOFER, AYUDANTE, USUARIO, etc.
}
