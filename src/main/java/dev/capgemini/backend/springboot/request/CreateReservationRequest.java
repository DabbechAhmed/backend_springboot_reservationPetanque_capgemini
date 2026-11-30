package dev.capgemini.backend.springboot.request;

import java.time.LocalDateTime;

public record CreateReservationRequest(
        Integer terrainId,
        Integer utilisateurId,
        Integer reservation,
        LocalDateTime dateDebut,
        LocalDateTime dateFin
) {
}
