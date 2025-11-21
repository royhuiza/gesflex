package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.TiendaDTO;
import com.example.proyecto.entity.Tienda;
import com.example.proyecto.mappers.TiendaMapper;
import com.example.proyecto.repository.TiendaRepository;
import com.example.proyecto.service.service.TiendaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TiendaServiceImpl implements TiendaService {

    private final TiendaRepository tiendaRepository;
    private final TiendaMapper tiendaMapper;

    public TiendaServiceImpl(TiendaRepository tiendaRepository, TiendaMapper tiendaMapper) {
        this.tiendaRepository = tiendaRepository;
        this.tiendaMapper = tiendaMapper;
    }
    @Override
    public TiendaDTO create(TiendaDTO tiendaDTO) throws ServiceException {
        try {
            Tienda tienda = tiendaMapper.toEntity(tiendaDTO);
            Tienda tiendaSaved = tiendaRepository.save(tienda);
            return tiendaMapper.toDTO(tiendaSaved);
        }catch(Exception e) {
            throw new ServiceException("Error al crear Tienda: "+e.getMessage());
        }
    }

    @Override
    public TiendaDTO update(Long aLong, TiendaDTO tiendaDTO) throws ServiceException {
        try {
            Tienda tienda1 = tiendaRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la tienda"));
            tienda1.setNombre(tiendaDTO.getNombre());
            tienda1.setRuc(tiendaDTO.getRuc());
            tienda1.setDireccion(tiendaDTO.getDireccion());
            tienda1.setTelefono(tiendaDTO.getTelefono());



            return tiendaMapper.toDTO(tiendaRepository.save(tienda1));
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la tienda: "+e);
        }
    }

    @Override
    public TiendaDTO findById(Long aLong) throws ServiceException {
        try {
            Tienda tienda1 =  tiendaRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la tienda"));
            return tiendaMapper.toDTO(tienda1);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer la tienda con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if(!tiendaRepository.findById(aLong).isPresent()){
                throw new ServiceException("No existe el cliente");
            }
            tiendaRepository.deleteById(aLong);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la tienda con id " + aLong, e);
        }
    }

    @Override
    public List<TiendaDTO> findAll() throws ServiceException {
        try {
            return tiendaMapper.toDTOs(tiendaRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar las tiendas " + e);
        }
    }
}
