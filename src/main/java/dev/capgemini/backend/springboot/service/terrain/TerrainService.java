package dev.capgemini.backend.springboot.service.terrain;

import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.entity.Coordonnees;
import dev.capgemini.backend.springboot.entity.Terrain;
import dev.capgemini.backend.springboot.exception.AlreadyExistsException;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.mapper.TerrainMapper;
import dev.capgemini.backend.springboot.repository.TerrainRepository;
import dev.capgemini.backend.springboot.request.UpdateTerrainRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@AllArgsConstructor
public class TerrainService {

    private final TerrainRepository terrainRepository;
    private final TerrainMapper terrainMapper;

    public TerrainDto getTerrainById(Integer terrainId){
        Terrain terrain =terrainRepository.findById(terrainId).orElseThrow(()-> new ResourceNotFoundException("Terrain introuvable"));
        return terrainMapper.toDto(terrain);
    }

    public List<TerrainDto> getAllTerrains() {
        return terrainRepository.findAll()
                .stream()
                .map(terrainMapper::toDto)
                .toList();
    }

    @Transactional
    public TerrainDto createTerrain(TerrainDto newTerrain){
        if(terrainRepository.existsByNomIgnoreCase(newTerrain.nom())){
            throw new AlreadyExistsException("Un terrain avec ce nom existe deja");
        }
        Terrain terrain= terrainMapper.toEntity(newTerrain);
        Terrain saved =terrainRepository.save(terrain);
        return terrainMapper.toDto(saved);
    }

    @Transactional
    public TerrainDto updateTerrain(Integer terrainId, UpdateTerrainRequest request) {
        Terrain terrain = terrainRepository.findById(terrainId)
                .orElseThrow(() -> new ResourceNotFoundException("Terrain introuvable : " + terrainId));

        terrain.setNom(request.nom());
        terrain.setDescription(request.description());

        // Mise à jour ou création de @OneToOne Coordonnees sans CoordonneesMapper
        if (request.coordonnees() == null) {
            terrain.setCoordonnees(null);
        } else {
            Coordonnees coord = terrain.getCoordonnees() != null
                    ? terrain.getCoordonnees()
                    : new Coordonnees();

            coord.setLatitude(request.coordonnees().latitude());
            coord.setLongitude(request.coordonnees().longitude());
            // adapte / ajoute ici les autres champs de ton entité Coordonnees

            if (terrain.getCoordonnees() == null) {
                terrain.setCoordonnees(coord);
            }
        }

        return terrainMapper.toDto(terrainRepository.save(terrain));
    }



    public void deleteTerrain(Integer terrainId){
        Terrain terrain =terrainRepository.findById(terrainId).orElseThrow(()-> new ResourceNotFoundException("Terrain introuvable"));
        terrainRepository.delete(terrain);

    }
}
