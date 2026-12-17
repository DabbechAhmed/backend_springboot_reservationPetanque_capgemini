package dev.capgemini.backend.springboot.request;

import java.time.LocalDateTime;

public record ReservationRequest(
        Integer terrainId,
        Integer reservation,
        LocalDateTime dateDebut,
        LocalDateTime dateFin
) {
}
