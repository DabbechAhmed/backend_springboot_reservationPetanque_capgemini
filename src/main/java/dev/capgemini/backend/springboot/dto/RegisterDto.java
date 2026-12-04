package dev.capgemini.backend.springboot.dto;

public record RegisterDto(
        String nom,
        String prenom,
        String mail,
        String password
) {
}
