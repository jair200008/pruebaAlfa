package com.example.backend.dto;

import lombok.Data;

@Data
public class UsuariosDTO {
    private Long id;
    private String nombre;
    private String email;
    private String password;
}
