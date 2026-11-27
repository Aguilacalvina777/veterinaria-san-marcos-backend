package cl.duoc.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthDtos {

    public record LoginRequest(
            @NotBlank(message = "El nombre de usuario es obligatorio") String username,
            @NotBlank(message = "La contraseña es obligatoria") String password
    ) {}

    public record TokenResponse(
            String token,
            String username,
            String rol,
            String nombre,
            String tipo
    ) {}

    public record RegisterRequest(
            @NotBlank String username,
            @NotBlank String password,
            @NotBlank String nombre,
            String email,
            String telefono,
            String rut
    ) {}

    public record UserInfoResponse(
            String username,
            String rol,
            String nombre,
            String email
    ) {}
}
