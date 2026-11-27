package cl.duoc.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record OrdenRequest(
        @NotBlank String clienteNombre,
        @NotBlank String clienteEmail,
        String direccion,
        String comuna,
        String notas,
        @NotNull Integer total,
        String metodoPago,
        @NotEmpty List<ItemDto> items
) {
    public record ItemDto(
            @NotBlank String codigo,
            @NotBlank String nombre,
            @NotNull Integer precio,
            @NotNull Integer cantidad,
            @NotNull Integer subtotal
    ) {}
}
