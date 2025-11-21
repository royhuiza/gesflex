package com.example.proyecto.service.service;

import com.example.proyecto.dto.EmpresaDTO;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.service.base.GenericService;

public interface EmpresaService extends GenericService<Empresa, EmpresaDTO, Long> {

    EmpresaDTO findByRuc(String ruc);   // 👈 método extra para RUC
}
