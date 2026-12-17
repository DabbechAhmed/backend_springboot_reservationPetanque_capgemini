package dev.capgemini.backend.springboot.service;


import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Role;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.exception.AlreadyExistsException;
import dev.capgemini.backend.springboot.mapper.UtilisateurMapper;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.request.CreateUtilisateurRequest;
import dev.capgemini.backend.springboot.service.user.UtilisateurService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UtilisateurServiceTest {

    @Mock
    private UtilisateurRepository utilisateurRepository;

    @Mock
    private UtilisateurMapper utilisateurMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UtilisateurService utilisateurService;

    @Test
    void createUtilisateur_shouldHashPasswordAndSave_whenEmailIsNew() {
        // Arrange
        CreateUtilisateurRequest request = new CreateUtilisateurRequest("Dupont", "Jean", "jean@test.com", "jdupont", "rawPass123");
        Utilisateur mappedUser = new Utilisateur();
        Utilisateur savedUser = new Utilisateur(1, "Dupont", "Jean", "jean@test.com", "hashedPass", "jdupont", Role.ROLE_USER, null);
        UtilisateurDto expectedDto = new UtilisateurDto(1, "Dupont", "Jean", "jean@test.com", "jdupont", Role.ROLE_USER);

        when(utilisateurRepository.existsByMail("jean@test.com")).thenReturn(false);
        when(utilisateurMapper.toEntity(request)).thenReturn(mappedUser);
        when(passwordEncoder.encode("rawPass123")).thenReturn("hashedPass");
        when(utilisateurRepository.save(mappedUser)).thenReturn(savedUser);
        when(utilisateurMapper.toDto(savedUser)).thenReturn(expectedDto);

        // Act
        UtilisateurDto result = utilisateurService.createUtilisateur(request);

        // Assert
        assertNotNull(result);
        assertEquals("hashedPass", mappedUser.getPassword());
        verify(utilisateurRepository).save(mappedUser);
    }

    @Test
    void createUtilisateur_shouldThrowException_whenEmailAlreadyExists() {
        // Arrange
        CreateUtilisateurRequest request = new CreateUtilisateurRequest("Dupont", "Jean", "jean@test.com", "jdupont", "rawPass123");
        when(utilisateurRepository.existsByMail("jean@test.com")).thenReturn(true);

        // Act & Assert
        assertThrows(AlreadyExistsException.class, () -> utilisateurService.createUtilisateur(request));
        verify(utilisateurRepository, never()).save(any());
    }
}