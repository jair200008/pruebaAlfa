package com.example.backend.business;

import com.example.backend.business.interfaces.IMembresiasService;
import com.example.backend.dto.MembresiasDTO;
import com.example.backend.entities.Membresias;
import com.example.backend.entities.Usuarios;
import com.example.backend.persistency.MembresiasRepository;
import com.example.backend.persistency.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MembresiasService implements IMembresiasService {

    private final MembresiasRepository membresiasRepository;
    private final UsuarioRepository usuarioRepository;

    public MembresiasService(MembresiasRepository membresiasRepository, UsuarioRepository usuarioRepository) {
        this.membresiasRepository = membresiasRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public MembresiasDTO crearMembresia(MembresiasDTO dto) {
        Membresias membresia = mapToEntity(dto);
        Membresias guardada = membresiasRepository.save(membresia);
        return mapToDTO(guardada);
    }

    @Override
    public MembresiasDTO actualizarMembresia(Long id, MembresiasDTO dto) {
        Membresias membresia = membresiasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada"));

        membresia.setTipo(dto.getTipo());
        membresia.setEstado(dto.isEstado());
        membresia.setFechaInicio(dto.getFechaInicio());

        return mapToDTO(membresiasRepository.save(membresia));
    }

    @Override
    public void eliminarMembresia(Long id) {
        if (!membresiasRepository.existsById(id)) {
            throw new RuntimeException("Membresía no encontrada");
        }
        membresiasRepository.deleteById(id);
    }

    @Override
    public MembresiasDTO buscarMembresia(Long id) {
        Membresias membresia = membresiasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada"));

        return mapToDTO(membresia);
    }

    @Override
    public List<MembresiasDTO> listarMembresias() {
        return membresiasRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private Membresias mapToEntity(MembresiasDTO dto) {
        Membresias m = new Membresias();
        m.setTipo(dto.getTipo());
        m.setEstado(dto.isEstado());
        m.setFechaInicio(dto.getFechaInicio());

        Usuarios usuario = usuarioRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        m.setUsuario(usuario);
        return m;
    }

    private MembresiasDTO mapToDTO(Membresias m) {
        MembresiasDTO dto = new MembresiasDTO();
        dto.setId(m.getId());
        dto.setUserId(m.getUsuario().getId());
        dto.setTipo(m.getTipo());
        dto.setEstado(m.isEstado());
        dto.setFechaInicio(m.getFechaInicio());
        return dto;
    }
}

