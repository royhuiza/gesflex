package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.UsuarioDTO;
import com.example.proyecto.entity.Persona;
import com.example.proyecto.entity.Usuario;
import com.example.proyecto.mappers.UsuarioMapper;
import com.example.proyecto.repository.PersonaRepository;
import com.example.proyecto.repository.UsuarioRepository;
import com.example.proyecto.service.service.UsuarioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PersonaRepository personaRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              PersonaRepository personaRepository,
                              UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.personaRepository = personaRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public UsuarioDTO create(UsuarioDTO usuarioDTO) throws ServiceException {
        try {
            Persona persona = personaRepository.findById(usuarioDTO.getPersonaId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Persona no encontrada ID: " + usuarioDTO.getPersonaId())
                    );

            Usuario usuario = usuarioMapper.toEntity(usuarioDTO);
            usuario.setPersona(persona);

            Usuario saved = usuarioRepository.save(usuario);
            return usuarioMapper.toDTO(saved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear usuario: " + e.getMessage(), e);
        }
    }

    @Override
    public UsuarioDTO update(Long id, UsuarioDTO usuarioDTO) throws ServiceException {
        try {
            Usuario usuario = usuarioRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado ID: " + id));

            Persona persona = personaRepository.findById(usuarioDTO.getPersonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada ID: " + usuarioDTO.getPersonaId()));

            usuario.setContrasena(usuarioDTO.getContrasena());
            usuario.setEstado(usuarioDTO.getEstado());
            usuario.setPersona(persona);

            Usuario updated = usuarioRepository.save(usuario);
            return usuarioMapper.toDTO(updated);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar usuario: " + id, e);
        }
    }

    @Override
    public UsuarioDTO findById(Long id) throws ServiceException {
        try {
            Usuario usuario = usuarioRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado ID: " + id));

            return usuarioMapper.toDTO(usuario);

        } catch (Exception e) {
            throw new ServiceException("Error al buscar usuario: " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!usuarioRepository.existsById(id)) {
                throw new ResourceNotFoundException("Usuario no encontrado ID: " + id);
            }
            usuarioRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar usuario ID: " + id, e);
        }
    }

    @Override
    public List<UsuarioDTO> findAll() throws ServiceException {
        try {
            return usuarioMapper.toDTOs(usuarioRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar usuarios", e);
        }
    }
}
