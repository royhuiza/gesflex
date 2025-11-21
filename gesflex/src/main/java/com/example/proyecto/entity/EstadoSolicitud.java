package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "ESTADO_SOLICITUD")
public class EstadoSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDESTADO_SOLICITUD")   // 👈 COINCIDE CON LA BD
    private Long id;

    @Column(name = "CODIGO", unique = true)
    private String codigo;

    @Column(name = "DESCRIPCION")
    private String descripcion;
}
