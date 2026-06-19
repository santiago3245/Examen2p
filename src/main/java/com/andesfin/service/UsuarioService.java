package com.andesfin.service;

import com.andesfin.dto.UsuarioDTO;
import com.andesfin.model.Usuario;

import java.util.List;
import java.util.UUID;

public interface UsuarioService {
    List<UsuarioDTO> obtenerTodos();
    UsuarioDTO obtenerPorId(UUID id);
    UsuarioDTO crearUsuario(Usuario usuario);
    UsuarioDTO actualizarUsuario(UUID id, Usuario usuario);
    void eliminarUsuario(UUID id);
    Usuario obtenerUsuarioEntity(UUID id);
}
