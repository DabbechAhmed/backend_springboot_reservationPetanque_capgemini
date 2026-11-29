package dev.capgemini.backend.springboot.dto;

public record TerrainDto(Integer id,
                         Integer quantite,
                         String nom,
                         String description,
                         CoordonneesDto coordonneesDto
) {
}
