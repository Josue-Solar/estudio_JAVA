package com.universidad.msmascotas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ═══════════════════════════════════════════════════
// DTO de ENTRADA: lo que el cliente envía en el body.
// Las validaciones (@NotBlank, @NotNull, @Min) viven
// aquí, no en la entidad. Separa responsabilidades:
//   - Entidad: estructura de la BD
//   - RequestDTO: estructura de la API
// ═══════════════════════════════════════════════════
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MascotaRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "La especie es obligatoria")
    private String especie;

    @Min(value = 0, message = "La edad no puede ser negativa")
    private Integer edad;

    @NotNull(message = "El especialidadId es obligatorio")
    private Long especialidadId;
}
