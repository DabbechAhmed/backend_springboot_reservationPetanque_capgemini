package dev.capgemini.backend.springboot.mapper;

import dev.capgemini.backend.springboot.dto.CoordonneesDto;
import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.entity.Coordonnees;
import dev.capgemini.backend.springboot.entity.Terrain;
import org.springframework.stereotype.Component;

@Component
public class TerrainMapper {

    public TerrainDto toDto(Terrain entity) {
        if (entity == null) {
            return null;
        }
        CoordonneesDto coordonneesDto = null;
        if(entity.getCoordonnees() != null){
            coordonneesDto= new CoordonneesDto(
                    entity.getCoordonnees().getLatitude(),
                    entity.getCoordonnees().getLongitude()
            );
        }
        return new TerrainDto(
                entity.getId(),
                entity.getQuantite(),
                entity.getNom(),
                entity.getDescription(),
                coordonneesDto
        );
    }

    public Terrain toEntity(TerrainDto dto) {
        if (dto == null) {
            return null;
        }
        Terrain terrain = new Terrain();
        terrain.setId(dto.id());
        terrain.setQuantite(dto.quantite());
        terrain.setNom(dto.nom());
        terrain.setDescription(dto.description());
        if (dto.coordonneesDto() != null) {
            Coordonnees coord = new Coordonnees();
            coord.setLatitude(dto.coordonneesDto().latitude());
            coord.setLongitude(dto.coordonneesDto().longitude());
            // Uses your bidirectional helper so coord.setTerrain(terrain) is called automatically
            terrain.setCoordonnees(coord);
        }
        return terrain;
    }

    public void updateEntity(TerrainDto dto, Terrain existingTerrain) {
        if (dto == null || existingTerrain == null) {
            return;
        }
        existingTerrain.setQuantite(dto.quantite());
        existingTerrain.setNom(dto.nom());
        existingTerrain.setDescription(dto.description());

        if (dto.coordonneesDto() != null) {
            Coordonnees coord = existingTerrain.getCoordonnees();
            if (coord == null) {
                coord = new Coordonnees();
                existingTerrain.setCoordonnees(coord);
            }
            coord.setLatitude(dto.coordonneesDto().latitude());
            coord.setLongitude(dto.coordonneesDto().longitude());
        } else {
            // Triggers orphanRemoval = true and deletes the old row from MariaDB
            existingTerrain.setCoordonnees(null);
        }
    }
}