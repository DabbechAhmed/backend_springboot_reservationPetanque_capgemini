package dev.capgemini.backend.springboot.service.terrain;

import dev.capgemini.backend.springboot.entity.Terrain;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.repository.TerrainRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TerrainService {

    private final TerrainRepository terrainRepository;

    public Terrain getTerrainById(Integer terrainId){
        return terrainRepository.findById(terrainId).orElseThrow(()-> new ResourceNotFoundException("Terrain introuvable"));
    }
}
