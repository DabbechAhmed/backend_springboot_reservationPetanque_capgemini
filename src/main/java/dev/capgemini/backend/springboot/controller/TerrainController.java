package dev.capgemini.backend.springboot.controller;

import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.request.UpdateTerrainRequest;
import dev.capgemini.backend.springboot.response.ApiResponse;
import dev.capgemini.backend.springboot.service.terrain.TerrainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("api/v1/terrains")
@RequiredArgsConstructor
public class TerrainController {

    private final TerrainService terrainService;

    @GetMapping("/{terrainId}")
    public ResponseEntity<TerrainDto> getTerrainById(@PathVariable Integer terrainId) {
        TerrainDto terrainDto = terrainService.getTerrainById(terrainId);
        return ResponseEntity.ok(terrainDto);
    }

    @GetMapping
    public ResponseEntity<List<TerrainDto>> getAllTerrains() {
        return ResponseEntity.ok(terrainService.getAllTerrains());
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<TerrainDto> createTerrain(@RequestBody TerrainDto newTerrain){
        TerrainDto terrainDto=terrainService.createTerrain(newTerrain);
        URI location = URI.create("/api/terrains/" + terrainDto.id());
        return  ResponseEntity.created(location).body(terrainDto);

    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/{terrainId}")
    public ResponseEntity<Void> deleteTerrain(@PathVariable Integer terrainId){
        terrainService.deleteTerrain(terrainId);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/{terrainId}")
    public ResponseEntity<TerrainDto> updateTerrain(
            @PathVariable Integer terrainId,
            @RequestBody UpdateTerrainRequest request
    ) {
        return ResponseEntity.ok(terrainService.updateTerrain(terrainId, request));
    }


}
