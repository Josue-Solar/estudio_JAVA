package com.universidad.msmascotas.config;

import com.universidad.msmascotas.model.Mascota;
import com.universidad.msmascotas.repository.MascotaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// ═══════════════════════════════════════════════════
// IMPORTANTE: Arrancar PRIMERO ms-especialidades.
// Los especialidadId 1-3 deben existir en ese servicio
// ANTES de que este DataInitializer los use.
// ═══════════════════════════════════════════════════
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MascotaRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            log.info(">>> Mascotas ya cargadas. Se omite inicialización.");
            return;
        }
        log.info(">>> Cargando mascotas iniciales...");
        repository.save(new Mascota(null, "Firulais", "Labrador",          3, 1L));
        repository.save(new Mascota(null, "Mia",      "Golden Retriever",  1, 1L));
        repository.save(new Mascota(null, "Luna",     "Gato Persa",        5, 2L));
        repository.save(new Mascota(null, "Rocky",    "Bulldog",           4, 2L));
        repository.save(new Mascota(null, "Nala",     "Poodle",            7, 3L));
        log.info(">>> 5 mascotas cargadas OK.");
    }
}
