package dev.capgemini.backend.springboot.service.user;

import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Role;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.exception.AlreadyExistsException;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.mapper.UtilisateurMapper;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.request.CreateUtilisateurRequest;
import dev.capgemini.backend.springboot.request.UpdateUtilisateurRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public UtilisateurDto createUtilisateur(CreateUtilisateurRequest createUserRequest){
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
    @Transactional
    public UtilisateurDto updateUtilisateur(Integer userId, UpdateUtilisateurRequest request, String currentAdminEmail) {
        Utilisateur utilisateur = utilisateurRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable : " + userId));

        boolean isSelf = utilisateur.getMail().equals(currentAdminEmail);


        if (isSelf && request.role() != Role.ROLE_ADMIN) {
            throw new IllegalStateException("Un administrateur ne peut pas retirer son propre rôle ADMIN.");
        }

        if (utilisateurRepository.existsByUsernameAndIdNot(request.username(), userId)) {
            throw new AlreadyExistsException("Ce nom d'utilisateur est déjà utilisé.");
        }

        if (utilisateurRepository.existsByMailAndIdNot(request.mail(), userId)) {
            throw new AlreadyExistsException("Cet email est déjà utilisé.");
        }

        utilisateur.setNom(request.nom());
        utilisateur.setPrenom(request.prenom());
        utilisateur.setUsername(request.username());
        utilisateur.setMail(request.mail());
        utilisateur.setRole(request.role());

        return utilisateurMapper.toDto(utilisateurRepository.save(utilisateur));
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
