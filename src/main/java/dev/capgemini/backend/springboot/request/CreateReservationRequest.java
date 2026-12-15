package dev.capgemini.backend.springboot.request;

import java.time.LocalDateTime;

public record CreateReservationRequest(
        Integer terrainId,
        Integer reservation,
        LocalDateTime dateDebut,
        LocalDateTime dateFin
) {
}
