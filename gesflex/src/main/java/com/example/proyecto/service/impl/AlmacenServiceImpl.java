package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.AlmacenDTO;
import com.example.proyecto.entity.Almacen;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.mappers.AlmacenMapper;
import com.example.proyecto.repository.AlmacenRepository;
import com.example.proyecto.repository.EmpresaRepository;
import com.example.proyecto.service.service.AlmacenService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AlmacenServiceImpl implements AlmacenService {

    private final AlmacenRepository almacenRepository;
    private final AlmacenMapper almacenMapper;
    private final EmpresaRepository empresaRepository;

    public AlmacenServiceImpl(AlmacenRepository almacenRepository, AlmacenMapper almacenMapper, EmpresaRepository empresaRepository) {
        this.almacenRepository = almacenRepository;
        this.almacenMapper = almacenMapper;
        this.empresaRepository = empresaRepository;
    }

    @Override
    public AlmacenDTO create(AlmacenDTO almacenDTO) throws ServiceException {
        try {
            Empresa empresa = empresaRepository.findById(almacenDTO.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + almacenDTO.getEmpresaId()));

            Almacen almacen = almacenMapper.toEntity(almacenDTO);
            almacen.setEmpresa(empresa);

            Almacen almacenSaved = almacenRepository.save(almacen);
            return almacenMapper.toDTO(almacenSaved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear el almacén: " + e.getMessage());
        }
    }

    @Override
    public AlmacenDTO update(Long aLong, AlmacenDTO almacenDTO) throws ServiceException {
        try {
            Almacen almacenExistente = almacenRepository.findById(aLong)
                    .orElseThrow(() -> new ResourceNotFoundException("Almacén no encontrado con ID: " + aLong));

            Empresa empresa = empresaRepository.findById(almacenDTO.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + almacenDTO.getEmpresaId()));

            almacenExistente.setNombre(almacenDTO.getNombre());
            almacenExistente.setPuertaCarga(almacenDTO.getPuertaCarga());
            almacenExistente.setContactoNombre(almacenDTO.getContactoNombre());
            almacenExistente.setContactoTelefono(almacenDTO.getContactoTelefono());

            almacenExistente.setEmpresa(empresa);

            Almacen actualizado = almacenRepository.save(almacenExistente);
            return almacenMapper.toDTO(actualizado);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el almacén: " + e.getMessage());
        }
    }

    @Override
    public AlmacenDTO findById(Long aLong) throws ServiceException {
        try {
            Almacen almacen = almacenRepository.findById(aLong)
                    .orElseThrow(() -> new ResourceNotFoundException("Almacén no encontrado con ID: " + aLong));

            return almacenMapper.toDTO(almacen);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar el almacén con ID: " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if (!almacenRepository.existsById(aLong)) {
                throw new ResourceNotFoundException("Almacén no encontrado con ID: " + aLong);
            }
            almacenRepository.deleteById(aLong);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el almacén con ID: " + aLong, e);
        }
    }

    @Override
    public List<AlmacenDTO> findAll() throws ServiceException {
        try {
            return almacenMapper.toDTOs(almacenRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar los almacenes " + e);
        }
        }
    }

