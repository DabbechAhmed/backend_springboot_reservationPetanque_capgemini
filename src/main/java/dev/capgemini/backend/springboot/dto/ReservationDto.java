package dev.capgemini.backend.springboot.dto;

import java.time.LocalDateTime;

public record ReservationDto(Integer id, UtilisateurDto utilisateurDto, TerrainDto terrainDto, Integer reservation,
                             LocalDateTime date_debut, LocalDateTime date_fin) {
}
