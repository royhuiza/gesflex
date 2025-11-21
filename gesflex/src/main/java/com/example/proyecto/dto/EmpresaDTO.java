package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmpresaDTO {
    private Long id;
    private String ruc;
    private String razonSocial;
    private String direccion;
    private String telefono;
    private String representanteLegal;
}