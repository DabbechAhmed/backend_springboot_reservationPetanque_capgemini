package dev.capgemini.backend.springboot.mapper;

import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Terrain;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.request.CreateUserRequest;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {

    public UtilisateurDto toDto(Utilisateur entity) {
        if (entity == null) {
            return null;
        }
        return new UtilisateurDto(
                entity.getId(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getMail(),
                entity.getUsername()
        );
    }
    public Utilisateur toEntity(CreateUserRequest createUserRequest) {
        if (createUserRequest == null) {
            return null;
        }
        Utilisateur utilisateur= new Utilisateur();
        utilisateur.setNom(createUserRequest.nom());
        utilisateur.setPrenom(createUserRequest.prenom());
        utilisateur.setMail(createUserRequest.mail());
        utilisateur.setPassword(createUserRequest.password());
        utilisateur.setUsername(createUserRequest.username());
        return utilisateur;
    }
}
