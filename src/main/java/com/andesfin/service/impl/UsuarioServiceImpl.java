package com.andesfin.service.impl;

import com.andesfin.dto.UsuarioDTO;
import com.andesfin.exception.ResourceNotFoundException;
import com.andesfin.model.Usuario;
import com.andesfin.repository.UsuarioRepository;
import com.andesfin.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioDTO> obtenerTodos() {
        log.debug("Obteniendo todos los usuarios");
        return usuarioRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDTO obtenerPorId(UUID id) {
        log.debug("Obteniendo usuario con id: {}", id);
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario", id.toString()));
        return convertToDTO(usuario);
    }

    @Override
    public UsuarioDTO crearUsuario(Usuario usuario) {
        log.info("Creando nuevo usuario con email: {}", usuario.getEmail());
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return convertToDTO(usuarioGuardado);
    }

    @Override
    public UsuarioDTO actualizarUsuario(UUID id, Usuario usuarioActualizado) {
        log.info("Actualizando usuario con id: {}", id);
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario", id.toString()));
        
        if (usuarioActualizado.getNombre() != null) {
            usuario.setNombre(usuarioActualizado.getNombre());
        }
        if (usuarioActualizado.getCapitalDisponible() != null) {
            usuario.setCapitalDisponible(usuarioActualizado.getCapitalDisponible());
        }
        
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return convertToDTO(usuarioGuardado);
    }

    @Override
    public void eliminarUsuario(UUID id) {
        log.info("Eliminando usuario con id: {}", id);
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario", id.toString());
        }
        usuarioRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario obtenerUsuarioEntity(UUID id) {
        log.debug("Obteniendo entidad Usuario con id: {}", id);
        return usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario", id.toString()));
    }

    private UsuarioDTO convertToDTO(Usuario usuario) {
        return UsuarioDTO.builder()
            .id(usuario.getId())
            .nombre(usuario.getNombre())
            .email(usuario.getEmail())
            .capital_disponible(usuario.getCapitalDisponible())
            .build();
    }
}
