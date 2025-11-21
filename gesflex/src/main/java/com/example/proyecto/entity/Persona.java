package com.example.proyecto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "PERSONA")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPERSONA")
    private Long id;

    @Column(name = "NOMBRE", nullable = false, length = 50)
    private String nombre;

    @Column(name = "APELLIDO", nullable = false, length = 80)
    private String apellido;

    // IMPORTANTE: para que no vuelva a quejarse del tipo CHAR
    @Column(name = "DNI", nullable = false, unique = true, columnDefinition = "CHAR(8)")
    private String dni;

    @Column(name = "EMAIL", length = 100)
    private String email;

    @Column(name = "TELEFONO", length = 15)
    private String telefono;

    @Column(name = "FECHA_NACIMIENTO")
    private LocalDate fechaNacimiento;
}
