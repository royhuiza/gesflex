package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.AyudanteDTO;
import com.example.proyecto.entity.Ayudante;
import com.example.proyecto.entity.Persona;
import com.example.proyecto.mappers.AyudanteMapper;
import com.example.proyecto.repository.AyudanteRepository;
import com.example.proyecto.repository.PersonaRepository;
import com.example.proyecto.service.service.AyudanteService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AyudanteServiceImpl implements AyudanteService {

    private final AyudanteRepository ayudanteRepository;
    private final AyudanteMapper ayudanteMapper;
    private final PersonaRepository personaRepository;

    public AyudanteServiceImpl(AyudanteRepository ayudanteRepository,
                               AyudanteMapper ayudanteMapper,
                               PersonaRepository personaRepository) {
        this.ayudanteRepository = ayudanteRepository;
        this.ayudanteMapper = ayudanteMapper;
        this.personaRepository = personaRepository;
    }

    @Override
    public AyudanteDTO create(AyudanteDTO ayudanteDTO) throws ServiceException {
        try {
            Persona persona = personaRepository.findById(ayudanteDTO.getPersonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada con ID: " + ayudanteDTO.getPersonaId()));

            Ayudante ayudante = ayudanteMapper.toEntity(ayudanteDTO);
            ayudante.setPersona(persona);

            Ayudante saved = ayudanteRepository.save(ayudante);
            return ayudanteMapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear el ayudante: " + e.getMessage(), e);
        }
    }

    @Override
    public AyudanteDTO update(Long id, AyudanteDTO ayudanteDTO) throws ServiceException {
        try {
            Ayudante ayudante = ayudanteRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Ayudante no encontrado con ID: " + id));

            Persona persona = personaRepository.findById(ayudanteDTO.getPersonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada con ID: " + ayudanteDTO.getPersonaId()));

            ayudante.setPersona(persona);
            ayudante.setActivo(ayudanteDTO.getActivo());

            Ayudante actualizado = ayudanteRepository.save(ayudante);
            return ayudanteMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el ayudante: " + e.getMessage(), e);
        }
    }

    @Override
    public AyudanteDTO findById(Long id) throws ServiceException {
        try {
            Ayudante ayudante = ayudanteRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Ayudante no encontrado con ID: " + id));
            return ayudanteMapper.toDTO(ayudante);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar el ayudante con ID: " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!ayudanteRepository.existsById(id)) {
                throw new ResourceNotFoundException("Ayudante no encontrado con ID: " + id);
            }
            ayudanteRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el ayudante con ID: " + id, e);
        }
    }

    @Override
    public List<AyudanteDTO> findAll() throws ServiceException {
        try {
            return ayudanteMapper.toDTOs(ayudanteRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar los ayudantes: " + e.getMessage(), e);
        }
    }
}
