package cl.duoc.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;

public record FichaRequest(
        Long mascotaId,
        @NotBlank String mascotaNombre,
        @NotBlank String veterinario,
        @NotBlank String motivo,
        String diagnostico,
        String tratamiento
) {}
