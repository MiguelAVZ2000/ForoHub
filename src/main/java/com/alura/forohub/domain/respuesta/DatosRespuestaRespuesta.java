package com.alura.forohub.domain.respuesta;

import java.time.LocalDateTime;

public record DatosRespuestaRespuesta(
    Long id,
    String mensaje,
    LocalDateTime fechaCreacion,
    boolean solucion,
    Long idTopico,
    Long idAutor
) {
    public DatosRespuestaRespuesta(Respuesta respuesta) {
        this(respuesta.getId(), respuesta.getMensaje(), respuesta.getFechaCreacion(),
                respuesta.isSolucion(), respuesta.getTopico().getId(), respuesta.getAutor().getId());
    }
}
