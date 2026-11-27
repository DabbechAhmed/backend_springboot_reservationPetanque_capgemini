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
    public ResponseEntity<ApiResponse> getTerrainById(@PathVariable Integer terrainId){
        try {

            TerrainDto terrainDto = terrainService.getTerrainById(terrainId);
            return ResponseEntity.ok(new ApiResponse("Terrain trouve !!",terrainDto));
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
        }
    }
}
