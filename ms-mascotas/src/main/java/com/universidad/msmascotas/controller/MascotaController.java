package com.universidad.msmascotas.controller;

import com.universidad.msmascotas.dto.MascotaRequestDTO;
import com.universidad.msmascotas.dto.MascotaResponseDTO;
import com.universidad.msmascotas.service.MascotaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@RequiredArgsConstructor
public class MascotaController {

    private final MascotaService mascotaService;

    @GetMapping
    public List<MascotaResponseDTO> obtenerTodas() {
        return mascotaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MascotaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return mascotaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/mascotas/especialidad/1 → mascotas de esa especialidad
    @GetMapping("/especialidad/{espId}")
    public List<MascotaResponseDTO> porEspecialidad(@PathVariable Long espId) {
        return mascotaService.obtenerPorEspecialidad(espId);
    }

    // GET /api/mascotas/buscar?especie=golden → búsqueda parcial JPQL
    @GetMapping("/buscar")
    public List<MascotaResponseDTO> buscarPorEspecie(@RequestParam String especie) {
        return mascotaService.buscarPorEspecie(especie);
    }

    // GET /api/mascotas/edad?min=1&max=5 → rango de edad JPQL
    @GetMapping("/edad")
    public List<MascotaResponseDTO> porEdad(@RequestParam int min, @RequestParam int max) {
        return mascotaService.buscarPorEdad(min, max);
    }

    @PostMapping
    public ResponseEntity<MascotaResponseDTO> crear(@Valid @RequestBody MascotaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mascotaService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MascotaResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody MascotaRequestDTO dto) {
        return mascotaService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mascotaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
