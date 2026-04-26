package com.universidad.msmascotas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ═══════════════════════════════════════════════════
// IMPORTANTE: No hay @ManyToOne hacia Especialidad.
// La relación es LÓGICA, no referenciada por FK en BD.
// Cada microservicio tiene su propia BD aislada.
// La integridad se garantiza por código (llamada HTTP).
// ═══════════════════════════════════════════════════
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mascotas")
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    // Raza/tipo: 'Labrador', 'Gato Persa', 'Yorkshire', etc.
    @Column(nullable = false, length = 100)
    private String especie;

    // Edad en años. Puede ser null si no se conoce.
    private Integer edad;

    // Solo el ID de la especialidad. NO hay FK en la BD.
    // ms-mascotas valida por HTTP que este ID exista en ms-especialidades.
    @Column(name = "especialidad_id", nullable = false)
    private Long especialidadId;
}
