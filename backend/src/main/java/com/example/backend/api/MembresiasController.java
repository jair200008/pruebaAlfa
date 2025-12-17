package com.example.backend.api;

import com.example.backend.business.interfaces.IMembresiasService;
import com.example.backend.dto.MembresiasDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/membresias")
public class MembresiasController {

    private final IMembresiasService membresiasService;

    public MembresiasController(IMembresiasService membresiasService) {
        this.membresiasService = membresiasService;
    }

    @PostMapping
    public ResponseEntity<MembresiasDTO> crearMembresia(
            @RequestBody MembresiasDTO membresia) {

        MembresiasDTO creada = membresiasService.crearMembresia(membresia);
        return ResponseEntity.status(201).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembresiasDTO> actualizarMembresia(
            @PathVariable Long id,
            @RequestBody MembresiasDTO membresia) {

        MembresiasDTO actualizada =
                membresiasService.actualizarMembresia(id, membresia);

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMembresia(@PathVariable Long id) {
        membresiasService.eliminarMembresia(id);
        return ResponseEntity.noContent().build(); // 204
    }

    @GetMapping
    public ResponseEntity<List<MembresiasDTO>> listarMembresias() {
        return ResponseEntity.ok(membresiasService.listarMembresias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembresiasDTO> buscarMembresia(@PathVariable Long id) {
        return ResponseEntity.ok(membresiasService.buscarMembresia(id));
    }
}
