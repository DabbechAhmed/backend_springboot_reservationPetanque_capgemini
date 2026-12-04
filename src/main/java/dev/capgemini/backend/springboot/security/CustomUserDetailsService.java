package dev.capgemini.backend.springboot.security;

import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    @Override
    public UserDetails loadUserByUsername(String mail) throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByMail(mail)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable avec l'email : " + mail));

        return CustomUserDetails.buildUserDetails(utilisateur);
    }
}