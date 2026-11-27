package dev.capgemini.backend.springboot.mapper;

import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.entity.Terrain;
import org.springframework.stereotype.Component;

@Component
public class TerrainMapper {

    public TerrainDto toDto(Terrain entity) {
        if (entity == null) {
            return null;
        }
        return new TerrainDto(
                entity.getId(),
                entity.getQuantite(),
                entity.getNom(),
                entity.getDescription()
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
        return terrain;
    }

    // Best practice for PUT updates: mutates an existing JPA-managed entity
    // without wiping out its ID or existing @OneToMany reservations list
    public void updateEntity(TerrainDto dto, Terrain existingEntity) {
        if (dto == null || existingEntity == null) {
            return;
        }
        existingEntity.setQuantite(dto.quantite());
        existingEntity.setNom(dto.nom());
        existingEntity.setDescription(dto.description());
    }
}