package dev.capgemini.backend.springboot.service.user;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.request.CreateUtilisateurRequest;
import dev.capgemini.backend.springboot.request.UpdateUtilisateurRequest;

import java.util.List;

public interface IUtilisateurService {
   Utilisateur getUtilisateurByEmail(String mail);
    UtilisateurDto getUtilisateurById(Integer userId);
   UtilisateurDto createUtilisateur(CreateUtilisateurRequest createUserRequest);

   UtilisateurDto updateUtilisateur(Integer userId,UpdateUtilisateurRequest updateUtilisateurRequest, String email);

   List<UtilisateurDto> getAllUtilisateurs();
    void deleteUserById(Integer useId);

}
