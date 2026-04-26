package com.universidad.msmascotas.repository;

import com.universidad.msmascotas.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {

    // Query Method estándar: Spring genera el SQL automáticamente
    // SELECT * FROM mascotas WHERE especialidad_id = ?
    List<Mascota> findByEspecialidadId(Long especialidadId);

    // JPQL: búsqueda parcial de especie, insensible a mayúsculas
    @Query("SELECT m FROM Mascota m WHERE LOWER(m.especie) LIKE LOWER(CONCAT('%', :especie, '%'))")
    List<Mascota> buscarPorEspecie(@Param("especie") String especie);

    // JPQL: rango de edad con ORDER BY ascendente
    // BETWEEN incluye los límites (min y max)
    @Query("SELECT m FROM Mascota m WHERE m.edad BETWEEN :min AND :max ORDER BY m.edad")
    List<Mascota> findByEdadBetween(@Param("min") int min, @Param("max") int max);
}
