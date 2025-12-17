package com.example.backend.business.interfaces;

import com.example.backend.dto.MembresiasDTO;

import java.util.List;
import java.util.Optional;

public interface IMembresiasService{
    MembresiasDTO crearMembresia(MembresiasDTO membresia);
    MembresiasDTO actualizarMembresia(Long id, MembresiasDTO membresia);
    void eliminarMembresia(Long id);
    MembresiasDTO buscarMembresia(Long id);
    List<MembresiasDTO> listarMembresias();
}
