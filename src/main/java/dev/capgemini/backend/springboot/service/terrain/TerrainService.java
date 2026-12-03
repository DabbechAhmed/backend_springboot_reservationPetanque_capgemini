package dev.capgemini.backend.springboot.service.terrain;

import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.entity.Terrain;
import dev.capgemini.backend.springboot.exception.AlreadyExistsException;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.mapper.TerrainMapper;
import dev.capgemini.backend.springboot.repository.TerrainRepository;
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
        TerrainDto terrainDto = terrainMapper.toDto(terrain);
        return terrainDto ;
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

    public void deleteTerrain(Integer terrainId){
        Terrain terrain =terrainRepository.findById(terrainId).orElseThrow(()-> new ResourceNotFoundException("Terrain introuvable"));
        terrainRepository.delete(terrain);

    }
}
