package com.example.backend.business;

import com.example.backend.business.interfaces.IUsuariosServices;
import com.example.backend.dto.UsuariosDTO;
import com.example.backend.entities.Usuarios;
import com.example.backend.persistency.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuariosServices implements IUsuariosServices {

    private final UsuarioRepository usuarioRepository;

    public UsuariosServices(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuariosDTO crearUsuario(UsuariosDTO dto) {
        Optional<Usuarios> usuarioExistente = usuarioRepository.findByEmail(dto.getEmail());

        if (usuarioExistente.isPresent()) {

            return null;
        }

        Usuarios usuario = mapToEntity(dto);
        Usuarios guardado = usuarioRepository.save(usuario);
        return mapToDTO(guardado);
    }
    @Override
    public UsuariosDTO actualizarUsuario(Long id, UsuariosDTO dto) {
        Usuarios usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());

        Usuarios actualizado = usuarioRepository.save(usuario);
        return mapToDTO(actualizado);
    }

    @Override
    public void eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    @Override
    public UsuariosDTO buscarUsuario(Long id) {
        Usuarios usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return mapToDTO(usuario);
    }

    @Override
    public List<UsuariosDTO> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private Usuarios mapToEntity(UsuariosDTO dto) {
        Usuarios usuarios = new Usuarios();
        usuarios.setNombre(dto.getNombre());
        usuarios.setEmail(dto.getEmail());
        usuarios.setPassword(dto.getPassword());
        return usuarios;
    }

    private UsuariosDTO mapToDTO(Usuarios usuarios) {
        UsuariosDTO dto = new UsuariosDTO();
        dto.setId(usuarios.getId());
        dto.setNombre(usuarios.getNombre());
        dto.setEmail(usuarios.getEmail());
        dto.setPassword(usuarios.getPassword());
        return dto;
    }
}
