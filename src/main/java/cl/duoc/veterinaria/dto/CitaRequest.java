package cl.duoc.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;

public record CitaRequest(
        @NotBlank String fecha,
        @NotBlank String hora,
        @NotBlank String mascotaNombre,
        String mascotaEspecie,
        String servicioCodigo,
        @NotBlank String servicioNombre,
        @NotBlank String tutorNombre,
        String tutorTelefono,
        String tutorEmail,
        String notas
) {}
