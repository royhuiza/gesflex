package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.PersonaDTO;
import com.example.proyecto.entity.Persona;
import com.example.proyecto.mappers.PersonaMapper;
import com.example.proyecto.repository.PersonaRepository;
import com.example.proyecto.service.service.PersonaService;
import jakarta.transaction.Transactional;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository personaRepository;
    private final PersonaMapper personaMapper;

    public PersonaServiceImpl(PersonaRepository personaRepository, PersonaMapper personaMapper) {
        this.personaRepository = personaRepository;
        this.personaMapper = personaMapper;
    }
    @Transactional
    @Override
    public PersonaDTO create(PersonaDTO personaDTO) throws ServiceException {
        try {
            Persona persona = personaMapper.toEntity(personaDTO);
            Persona personaSaved = personaRepository.save(persona);
            return personaMapper.toDTO(personaSaved);
        }catch(Exception e) {
            throw new ServiceException("Error al crear Persona: "+e.getMessage());
        }
    }
    @Transactional
    @Override
    public PersonaDTO update(Long aLong, PersonaDTO personaDTO) throws ServiceException {
        try {
            Persona persona1 = personaRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la persona"));
            persona1.setNombre(personaDTO.getNombre());
            persona1.setApellido(personaDTO.getApellido());
            persona1.setDni(personaDTO.getDni());
            persona1.setEmail(personaDTO.getEmail());
            persona1.setTelefono(personaDTO.getTelefono());
            persona1.setFechaNacimiento(personaDTO.getFechaNacimiento());


            return personaMapper.toDTO(personaRepository.save(persona1));
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la persona: "+e);
        }
    }

    @Override
    public PersonaDTO findById(Long aLong) throws ServiceException {
        try {
            Persona persona1 =  personaRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la persona"));
            return personaMapper.toDTO(persona1);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer la persona con id " + aLong, e);
        }
    }
    @Transactional
    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if(!personaRepository.findById(aLong).isPresent()){
                throw new ServiceException("No existe la persona");
            }
            personaRepository.deleteById(aLong);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la persona con id " + aLong, e);
        }

    }

    @Override
    public List<PersonaDTO> findAll() throws ServiceException {
        try {
            return personaMapper.toDTOs(personaRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar las personas " + e);
        }
    }
    }

