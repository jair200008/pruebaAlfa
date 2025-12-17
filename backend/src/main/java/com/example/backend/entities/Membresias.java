package com.example.backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "membresias")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Membresias {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Usuarios usuario;

    @Column(name = "tipo")
    private String tipo;

    @Column(name="estado")
    private boolean estado;

    @Column(name="fecha_inicio")
    private String fechaInicio;

}
