package com.universidad.msmascotas.service;

import com.universidad.msmascotas.dto.MascotaRequestDTO;
import com.universidad.msmascotas.dto.MascotaResponseDTO;
import com.universidad.msmascotas.model.Mascota;
import com.universidad.msmascotas.repository.MascotaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MascotaService {

    private final MascotaRepository mascotaRepository;

    // WebClient inyectado desde el @Bean definido en AppConfig.
    // Se comporta igual que inyectar un Repository.
    private final WebClient webClient;

    // ── Mapeo Entidad → ResponseDTO ──────────────────
    private MascotaResponseDTO mapToDTO(Mascota m) {
        return new MascotaResponseDTO(
                m.getId(), m.getNombre(), m.getEspecie(),
                m.getEdad(), m.getEspecialidadId());
    }

    // ═══════════════════════════════════════════════════
    // COMUNICACIÓN CON ms-especialidades VÍA WEBCLIENT
    //
    // Cadena fluida (builder pattern):
    //   webClient.get()            → método HTTP GET
    //   .uri("/api/...", id)       → ruta relativa + variables
    //   .retrieve()                → ejecuta la petición
    //   .bodyToMono(String.class)  → tipo de respuesta esperado
    //   .block()                   → bloquea hasta tener respuesta
    //                                (uso síncrono de WebClient)
    //
    // Excepciones:
    //   WebClientResponseException.NotFound → ms-especialidades respondió 404
    //   Exception general → ms-especialidades no responde / error de red
    // ═══════════════════════════════════════════════════
    private void validarEspecialidad(Long especialidadId) {
        try {
            webClient.get()
                    .uri("/api/especialidades/{id}", especialidadId)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            log.info(">>> Especialidad {} validada correctamente (WebClient)", especialidadId);

        } catch (WebClientResponseException.NotFound e) {
            throw new RuntimeException(
                    "La especialidad con id " + especialidadId + " no existe en ms-especialidades.");
        } catch (Exception e) {
            throw new RuntimeException(
                    "No se puede conectar con ms-especialidades: " + e.getMessage());
        }
    }

    // ── CRUD ─────────────────────────────────────────
    public List<MascotaResponseDTO> obtenerTodas() {
        return mascotaRepository.findAll().stream()
                .map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<MascotaResponseDTO> obtenerPorId(Long id) {
        return mascotaRepository.findById(id).map(this::mapToDTO);
    }

    public List<MascotaResponseDTO> obtenerPorEspecialidad(Long espId) {
        return mascotaRepository.findByEspecialidadId(espId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<MascotaResponseDTO> buscarPorEspecie(String especie) {
        return mascotaRepository.buscarPorEspecie(especie)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<MascotaResponseDTO> buscarPorEdad(int min, int max) {
        return mascotaRepository.findByEdadBetween(min, max)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public MascotaResponseDTO guardar(MascotaRequestDTO dto) {
        validarEspecialidad(dto.getEspecialidadId());
        Mascota m = new Mascota(null, dto.getNombre(), dto.getEspecie(),
                dto.getEdad(), dto.getEspecialidadId());
        return mapToDTO(mascotaRepository.save(m));
    }

    public Optional<MascotaResponseDTO> actualizar(Long id, MascotaRequestDTO dto) {
        return mascotaRepository.findById(id).map(existente -> {
            validarEspecialidad(dto.getEspecialidadId());
            existente.setNombre(dto.getNombre());
            existente.setEspecie(dto.getEspecie());
            existente.setEdad(dto.getEdad());
            existente.setEspecialidadId(dto.getEspecialidadId());
            return mapToDTO(mascotaRepository.save(existente));
        });
    }

    public void eliminar(Long id) {
        mascotaRepository.deleteById(id);
    }
}
