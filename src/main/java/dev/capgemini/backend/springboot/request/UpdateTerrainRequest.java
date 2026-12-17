package dev.capgemini.backend.springboot.request;

import dev.capgemini.backend.springboot.dto.CoordonneesDto;

public record UpdateTerrainRequest(
        String nom,
        String description,
        CoordonneesDto coordonnees

) {
}
