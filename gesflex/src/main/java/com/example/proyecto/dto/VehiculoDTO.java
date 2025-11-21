package com.example.proyecto.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class VehiculoDTO {

    private Long id;

    private Long empresaId;
    private String empresaRazonSocial;  // 👈 OBLIGATORIO

    private Long tipoVehiculoId;
    private String tipoVehiculoNombre;  // 👈 OBLIGATORIO

    private Long estadoVehiculoId;

    private String placa;
    private String marca;
    private String modelo;

    private BigDecimal capacidadKg;
    private BigDecimal capacidadM3;
}
