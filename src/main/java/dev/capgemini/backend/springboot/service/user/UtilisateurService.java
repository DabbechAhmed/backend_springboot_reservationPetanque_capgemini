package dev.capgemini.backend.springboot.service.user;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.mapper.UtilisateurMapper;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.request.CreateUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UtilisateurService implements IUtilisateurService{

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;


    @Override
    public Utilisateur getUtilisateurByEmail(String mail) {
        return Optional.ofNullable(utilisateurRepository.getUtilisateursByMail(mail)).orElseThrow(()-> new ResourceNotFoundException("Utilisateur introuvable"));

    }

    public UtilisateurDto getUtilisateurById(Integer userId){
        Utilisateur user= utilisateurRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("utilisateur introuvable"));
        return utilisateurMapper.toDto(user);
    }

    public UtilisateurDto createUtilisateur(CreateUserRequest createUserRequest){
        Utilisateur utilisateur = utilisateurMapper.toEntity(createUserRequest);
        if (utilisateur !=null){
            utilisateurRepository.save(utilisateur);
        }
        return utilisateurMapper.toDto(utilisateur);
    }


}
