package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.EmpresaDTO;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.mappers.EmpresaMapper;
import com.example.proyecto.repository.EmpresaRepository;
import com.example.proyecto.service.service.EmpresaService;
import jakarta.transaction.Transactional;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaServiceImpl implements EmpresaService {

    private final EmpresaRepository empresaRepository;
    private final EmpresaMapper empresaMapper;

    public EmpresaServiceImpl(EmpresaRepository empresaRepository,
                              EmpresaMapper empresaMapper) {
        this.empresaRepository = empresaRepository;
        this.empresaMapper = empresaMapper;
    }

    @Override
    public EmpresaDTO create(EmpresaDTO empresaDTO) throws ServiceException {
        try {
            Empresa empresa = empresaMapper.toEntity(empresaDTO);
            Empresa saved = empresaRepository.save(empresa);
            return empresaMapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear la empresa: " + e.getMessage(), e);
        }
    }

    @Override
    public EmpresaDTO update(Long id, EmpresaDTO empresaDTO) throws ServiceException {
        try {
            Empresa empresaExistente = empresaRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + id));

            empresaExistente.setRuc(empresaDTO.getRuc());
            empresaExistente.setRazonSocial(empresaDTO.getRazonSocial());
            empresaExistente.setDireccion(empresaDTO.getDireccion());
            empresaExistente.setTelefono(empresaDTO.getTelefono());
            empresaExistente.setRepresentanteLegal(empresaDTO.getRepresentanteLegal());

            Empresa actualizada = empresaRepository.save(empresaExistente);
            return empresaMapper.toDTO(actualizada);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la empresa: " + e.getMessage(), e);
        }
    }

    @Override
    public EmpresaDTO findById(Long id) throws ServiceException {
        try {
            Empresa empresa = empresaRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + id));
            return empresaMapper.toDTO(empresa);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar la empresa con ID: " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!empresaRepository.existsById(id)) {
                throw new ResourceNotFoundException("Empresa no encontrada con ID: " + id);
            }
            empresaRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la empresa con ID: " + id, e);
        }
    }

    @Override
    public List<EmpresaDTO> findAll() throws ServiceException {
        try {
            return empresaMapper.toDTOs(empresaRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar las empresas: " + e.getMessage(), e);
        }
    }

    // 🔎 AQUÍ LA MAGIA DEL RUC
    @Override
    public EmpresaDTO findByRuc(String ruc) {
        Empresa empresa = empresaRepository.findByRuc(ruc)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con RUC: " + ruc));

        return empresaMapper.toDTO(empresa);
    }
}
