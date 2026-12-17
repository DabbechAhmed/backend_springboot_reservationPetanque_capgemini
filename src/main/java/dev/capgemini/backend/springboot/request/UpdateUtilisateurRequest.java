package dev.capgemini.backend.springboot.request;

import dev.capgemini.backend.springboot.entity.Role;

public record UpdateUtilisateurRequest(
        String nom,
        String prenom,
        String username,
        String mail,
        Role role
) {
}
