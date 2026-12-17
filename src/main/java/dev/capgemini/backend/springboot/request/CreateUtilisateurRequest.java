package dev.capgemini.backend.springboot.request;

public record CreateUtilisateurRequest(
        String nom,
        String prenom,
        String mail,
        String username,
        String password) {
}
