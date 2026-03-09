package com.alura.forohub.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosActualizarTopico(
    @NotBlank String titulo,
    @NotBlank String mensaje,
    @NotNull Status status,
    @NotNull Long idUsuario,
    @NotNull Long idCurso
) {
}
