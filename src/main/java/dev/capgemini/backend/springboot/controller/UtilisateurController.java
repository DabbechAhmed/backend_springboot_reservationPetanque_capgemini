package dev.capgemini.backend.springboot.controller;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.request.CreateUtilisateurRequest;
import dev.capgemini.backend.springboot.request.UpdateUtilisateurRequest;
import dev.capgemini.backend.springboot.security.CustomUserDetails;
import dev.capgemini.backend.springboot.service.user.IUtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@PreAuthorize("hasRole('ROLE_ADMIN')")
@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UtilisateurController {

    private final IUtilisateurService utilisateurService;

    @GetMapping("/{userId}")
    public ResponseEntity<UtilisateurDto> getUserById(@PathVariable Integer userId){

            UtilisateurDto utilisateurDto= utilisateurService.getUtilisateurById(userId);
            return ResponseEntity.ok(utilisateurDto);

    }

    @PostMapping
    public ResponseEntity<UtilisateurDto> createUtilisateur(@RequestBody CreateUtilisateurRequest createUserRequest){
        UtilisateurDto utilisateurDto=utilisateurService.createUtilisateur(createUserRequest);
        URI location = URI.create("/api/users/" + utilisateurDto.id());
        return ResponseEntity.created(location).body(utilisateurDto);
    }

    @GetMapping("/")
    public ResponseEntity<List<UtilisateurDto>> getAllUtilisateurs (){
        List<UtilisateurDto> utilisateurDtoList=utilisateurService.getAllUtilisateurs();
        return ResponseEntity.ok(utilisateurDtoList);
    }
    @PutMapping("/{userId}")
    public ResponseEntity<UtilisateurDto> updateUtilisateur(
            @PathVariable Integer userId,
            @RequestBody UpdateUtilisateurRequest request,
            @AuthenticationPrincipal CustomUserDetails currentAdmin
    ) {
        return ResponseEntity.ok(
                utilisateurService.updateUtilisateur(userId, request, currentAdmin.getUsername())
        );
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Integer userId){
        utilisateurService.deleteUserById(userId);
        return ResponseEntity.noContent().build();
    }




}
