package dev.capgemini.backend.springboot.controller;

import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.response.ApiResponse;
import dev.capgemini.backend.springboot.service.terrain.TerrainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.NOT_FOUND;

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
}
