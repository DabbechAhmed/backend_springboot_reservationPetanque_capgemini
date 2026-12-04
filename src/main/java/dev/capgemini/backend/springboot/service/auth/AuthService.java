package dev.capgemini.backend.springboot.service.auth;

import dev.capgemini.backend.springboot.dto.JwtDto;
import dev.capgemini.backend.springboot.dto.LoginDto;
import dev.capgemini.backend.springboot.dto.RegisterDto;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.security.CustomUserDetails;
import dev.capgemini.backend.springboot.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    public final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UtilisateurRepository utilisateurRepository;

    @Transactional
    public JwtDto register(RegisterDto request) {
        if (utilisateurRepository.existsByMail(request.mail())) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet email : " + request.mail());
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(request.nom());
        utilisateur.setPrenom(request.prenom());
        utilisateur.setMail(request.mail());
        // Hachage irréversible BCrypt avant stockage en base
        utilisateur.setPassword(passwordEncoder.encode(request.password()));

        Utilisateur savedUser = utilisateurRepository.save(utilisateur);

        CustomUserDetails userDetails = CustomUserDetails.buildUserDetails(savedUser);
        String jwtToken = jwtService.generateToken(userDetails);

        return new JwtDto(jwtToken);
    }

    public JwtDto login(LoginDto request) {
        // Déclenche CustomUserDetailsService + BCryptPasswordEncoder

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.mail(), request.password())
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String jwtToken = jwtService.generateToken(userDetails);

        return new JwtDto(jwtToken);
    }
}
