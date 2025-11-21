package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.ChoferDTO;
import com.example.proyecto.entity.Chofer;
import com.example.proyecto.entity.Persona;
import com.example.proyecto.mappers.ChoferMapper;
import com.example.proyecto.repository.ChoferRepository;
import com.example.proyecto.repository.PersonaRepository;
import com.example.proyecto.service.service.ChoferService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChoferServiceImpl implements ChoferService {

    private final ChoferRepository choferRepository;
    private final ChoferMapper choferMapper;
    private final PersonaRepository personaRepository;

    public ChoferServiceImpl(ChoferRepository choferRepository,
                             ChoferMapper choferMapper,
                             PersonaRepository personaRepository) {
        this.choferRepository = choferRepository;
        this.choferMapper = choferMapper;
        this.personaRepository = personaRepository;
    }

    @Override
    public ChoferDTO create(ChoferDTO choferDTO) throws ServiceException {
        try {
            Persona persona = personaRepository.findById(choferDTO.getPersonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada con ID: " + choferDTO.getPersonaId()));

            Chofer chofer = choferMapper.toEntity(choferDTO);
            chofer.setPersona(persona);

            Chofer saved = choferRepository.save(chofer);
            return choferMapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear el chofer: " + e.getMessage(), e);
        }
    }

    @Override
    public ChoferDTO update(Long id, ChoferDTO choferDTO) throws ServiceException {
        try {
            Chofer chofer = choferRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Chofer no encontrado con ID: " + id));

            Persona persona = personaRepository.findById(choferDTO.getPersonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada con ID: " + choferDTO.getPersonaId()));

            chofer.setPersona(persona);
            chofer.setLicencia(choferDTO.getLicencia());
            chofer.setCategoria(choferDTO.getCategoria());
            chofer.setActivo(choferDTO.getActivo());

            Chofer actualizado = choferRepository.save(chofer);
            return choferMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el chofer: " + e.getMessage(), e);
        }
    }

    @Override
    public ChoferDTO findById(Long id) throws ServiceException {
        try {
            Chofer chofer = choferRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Chofer no encontrado con ID: " + id));
            return choferMapper.toDTO(chofer);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar el chofer con ID: " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!choferRepository.existsById(id)) {
                throw new ResourceNotFoundException("Chofer no encontrado con ID: " + id);
            }
            choferRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el chofer con ID: " + id, e);
        }
    }

    @Override
    public List<ChoferDTO> findAll() throws ServiceException {
        try {
            return choferMapper.toDTOs(choferRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar los choferes: " + e.getMessage(), e);
        }
    }
}
