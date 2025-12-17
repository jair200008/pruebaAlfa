package com.example.backend.business.interfaces;

import com.example.backend.dto.UsuariosDTO;

import java.util.List;

public interface IUsuariosServices {

    UsuariosDTO crearUsuario(UsuariosDTO usuariosDTO);

    UsuariosDTO actualizarUsuario(Long id, UsuariosDTO usuariosDTO);

    void eliminarUsuario(Long id);

    UsuariosDTO buscarUsuario(Long id);

    List<UsuariosDTO> listarUsuarios();
}
