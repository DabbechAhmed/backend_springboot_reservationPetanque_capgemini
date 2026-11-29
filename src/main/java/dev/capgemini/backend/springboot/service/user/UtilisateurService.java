package dev.capgemini.backend.springboot.service.user;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.exception.AlreadyExistsException;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.mapper.UtilisateurMapper;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.request.CreateUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UtilisateurService implements IUtilisateurService{

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public Utilisateur getUtilisateurByEmail(String mail) {
        return utilisateurRepository.getUtilisateursByMail(mail).orElseThrow(()-> new ResourceNotFoundException("Utilisateur introuvable"));

    }

    public UtilisateurDto getUtilisateurById(Integer userId){
        Utilisateur user= utilisateurRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("utilisateur introuvable"));
        return utilisateurMapper.toDto(user);
    }

    public UtilisateurDto createUtilisateur(CreateUserRequest createUserRequest){
        if(utilisateurRepository.existsByMail(createUserRequest.mail())){
            throw new AlreadyExistsException("Utilisateur deja present !");
        }

        if (utilisateurRepository.existsByUsername(createUserRequest.username())){
            throw new AlreadyExistsException("Username deja utilise !");
        }
        Utilisateur utilisateur = utilisateurMapper.toEntity(createUserRequest);
        utilisateur.setPassword(passwordEncoder.encode(createUserRequest.password()));
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        return utilisateurMapper.toDto(saved);
    }

    @Override
    public List<UtilisateurDto> getAllUtilisateurs() {
        return utilisateurRepository.findAll().stream().map(utilisateurMapper::toDto).toList();
    }

    public void deleteUserById(Integer userId){
        Utilisateur user = utilisateurRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("Utilisateur Introuvable"));
        utilisateurRepository.delete(user);
    }
}
