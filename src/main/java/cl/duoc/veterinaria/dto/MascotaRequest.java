package cl.duoc.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;

public record MascotaRequest(
        @NotBlank String nombre,
        @NotBlank String especie,
        String raza,
        Integer edad,
        String sexo,
        String peso,
        String chipNumero,
        Long clienteId
) {}
