package com.example.backend.dto;

import lombok.Data;

@Data
public class MembresiasDTO {
    private Long id;
    private Long userId;
    private String tipo;
    private boolean estado;
    private String fechaInicio;
}
