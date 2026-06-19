package ec.edu.espe.usuarios.services;

import ec.edu.espe.usuarios.dto.UsuarioDTO;

import java.util.List;
import java.util.UUID;

public interface UsuarioService {
    List<UsuarioDTO> getAllUsuarios();
    UsuarioDTO getUsuarioById(UUID id);
    UsuarioDTO createUsuario(UsuarioDTO dto);
    UsuarioDTO updateUsuario(UUID id, UsuarioDTO dto);
    void deleteUsuario(UUID id);
}
