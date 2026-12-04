package dev.capgemini.backend.springboot.repository;

import dev.capgemini.backend.springboot.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur,Integer> {

    Optional<Utilisateur> getUtilisateursByMail(String mail);

    boolean existsByMail(String mail);

    boolean existsByUsername(String username);

    Optional<Utilisateur> findByMail(String mail);
}
