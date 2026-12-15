package dev.capgemini.backend.springboot.controller;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.request.CreateUserRequest;
import dev.capgemini.backend.springboot.response.ApiResponse;
import dev.capgemini.backend.springboot.service.user.IUtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;


@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UtilisateurController {

    private final IUtilisateurService utilisateurService;

    @GetMapping("/{userId}")
    public ResponseEntity<UtilisateurDto> getUserById(@RequestParam Integer userId){

            UtilisateurDto utilisateurDto= utilisateurService.getUtilisateurById(userId);
            return ResponseEntity.ok(utilisateurDto);

    }

    @PostMapping
    public ResponseEntity<UtilisateurDto> createUtilisateur(@RequestBody CreateUserRequest createUserRequest){
        UtilisateurDto utilisateurDto=utilisateurService.createUtilisateur(createUserRequest);
        URI location = URI.create("/api/users/" + utilisateurDto.id());
        return ResponseEntity.created(location).body(utilisateurDto);
    }

    @GetMapping("/")
    public ResponseEntity<List<UtilisateurDto>> getAllUtilisateurs (){
        List<UtilisateurDto> utilisateurDtoList=utilisateurService.getAllUtilisateurs();
        return ResponseEntity.ok(utilisateurDtoList);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Integer userId){
        utilisateurService.deleteUserById(userId);
        return ResponseEntity.noContent().build();
    }




}
