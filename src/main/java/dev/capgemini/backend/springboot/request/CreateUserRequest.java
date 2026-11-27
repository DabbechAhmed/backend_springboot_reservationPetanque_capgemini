package dev.capgemini.backend.springboot.request;

public record CreateUserRequest(
        String nom,
        String prenom,
        String mail,
        String username,
        String password) {
}
