package dev.capgemini.backend.springboot.controller;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.request.CreateUserRequest;
import dev.capgemini.backend.springboot.response.ApiResponse;
import dev.capgemini.backend.springboot.service.user.IUtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

import static org.springframework.http.HttpStatus.NOT_FOUND;


@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UtilisateurController {

    private final IUtilisateurService utilisateurService;

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse> getUserById(@RequestParam Integer userId){
        try {
            Utilisateur user= utilisateurService.getUtilisateurById(userId);
            return ResponseEntity.ok(new ApiResponse("Utilisateur trouver",user));
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null ));
        }
    }

    @PostMapping
    public ResponseEntity<UtilisateurDto> createUtilisateur(@RequestBody CreateUserRequest createUserRequest){
        UtilisateurDto utilisateurDto=utilisateurService.createUtilisateur(createUserRequest);
        URI location = URI.create("/api/terrains/" + utilisateurDto.id());

        return ResponseEntity.created(location).body(utilisateurDto);
    }




}
