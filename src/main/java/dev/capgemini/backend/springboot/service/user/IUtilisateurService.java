package dev.capgemini.backend.springboot.service.user;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.request.CreateUserRequest;

import java.util.List;

public interface IUtilisateurService {
   Utilisateur getUtilisateurByEmail(String mail);
    UtilisateurDto getUtilisateurById(Integer userId);
   UtilisateurDto createUtilisateur(CreateUserRequest createUserRequest);

   List<UtilisateurDto> getAllUtilisateurs();

    void deleteUserById(Integer useId);

}
