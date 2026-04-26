package com.universidad.msmascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO de SALIDA: lo que el servidor devuelve al cliente.
// Separar Request y Response permite evolucionar la API
// sin exponer campos internos de la entidad.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MascotaResponseDTO {
    private Long id;
    private String nombre;
    private String especie;
    private Integer edad;
    private Long especialidadId;
}
