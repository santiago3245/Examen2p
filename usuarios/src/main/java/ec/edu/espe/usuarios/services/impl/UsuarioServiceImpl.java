package ec.edu.espe.usuarios.services.impl;

import ec.edu.espe.usuarios.dto.UsuarioDTO;
import ec.edu.espe.usuarios.entity.Usuario;
import ec.edu.espe.usuarios.repository.UsuarioRepository;
import ec.edu.espe.usuarios.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioDTO> getAllUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDTO getUsuarioById(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario not found with ID: " + id));
        return convertToDTO(usuario);
    }

    @Override
    @Transactional
    public UsuarioDTO createUsuario(UsuarioDTO dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new ec.edu.espe.usuarios.exception.EmailAlreadyExistsException("El email '" + dto.getEmail() + "' ya se encuentra registrado.");
        }
        Usuario usuario = Usuario.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .capitalDisponible(dto.getCapitalDisponible())
                .build();
        return convertToDTO(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public UsuarioDTO updateUsuario(UUID id, UsuarioDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario not found with ID: " + id));

        usuarioRepository.findByEmail(dto.getEmail()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new ec.edu.espe.usuarios.exception.EmailAlreadyExistsException("El email '" + dto.getEmail() + "' ya se encuentra registrado.");
            }
        });

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setCapitalDisponible(dto.getCapitalDisponible());

        return convertToDTO(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public void deleteUsuario(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario not found with ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioDTO convertToDTO(Usuario usuario) {
        return UsuarioDTO.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .capitalDisponible(usuario.getCapitalDisponible())
                .createdAt(usuario.getCreatedAt())
                .updatedAt(usuario.getUpdatedAt())
                .build();
    }
}
