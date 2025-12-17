package com.example.backend.api;

import com.example.backend.business.interfaces.IUsuariosServices;
import com.example.backend.dto.UsuariosDTO;
import com.example.backend.entities.Usuarios;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/usuarios")
public class UsuarioController {

    private final IUsuariosServices usuariosServices;

    public UsuarioController(IUsuariosServices usuariosServices) {
        this.usuariosServices = usuariosServices;
    }

    @PostMapping
    public ResponseEntity<?> crearUsuario(@RequestBody UsuariosDTO usuario) {
        UsuariosDTO creado = usuariosServices.crearUsuario(usuario);

        if (creado == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("El email " + usuario.getEmail() + " ya está registrado");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(creado);

    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarUsuario(
            @PathVariable Long id,
            @RequestBody UsuariosDTO usuario) {

        usuariosServices.actualizarUsuario(id, usuario);
        return ResponseEntity.ok("Usuario actualizado correctamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        usuariosServices.eliminarUsuario(id);
        return ResponseEntity.ok("Usuario eliminado correctamente");
    }

    @GetMapping
    public ResponseEntity<List<UsuariosDTO>> listarUsuarios() {
        return ResponseEntity.ok(usuariosServices.listarUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuariosDTO> buscarUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(usuariosServices.buscarUsuario(id));
    }
}
