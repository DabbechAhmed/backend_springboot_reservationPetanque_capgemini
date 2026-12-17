package dev.capgemini.backend.springboot.dto;

import dev.capgemini.backend.springboot.entity.Role;

public record UtilisateurDto(Integer id, String nom, String prenom, String mail, String username, Role role) {
}
