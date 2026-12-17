package dev.capgemini.backend.springboot.service.reservation;

import dev.capgemini.backend.springboot.dto.ReservationDto;
import dev.capgemini.backend.springboot.entity.Reservation;
import dev.capgemini.backend.springboot.entity.Terrain;
import dev.capgemini.backend.springboot.entity.Utilisateur;
import dev.capgemini.backend.springboot.exception.ResourceNotFoundException;
import dev.capgemini.backend.springboot.mapper.ReservationMapper;
import dev.capgemini.backend.springboot.repository.ReservationRepository;
import dev.capgemini.backend.springboot.repository.TerrainRepository;
import dev.capgemini.backend.springboot.repository.UtilisateurRepository;
import dev.capgemini.backend.springboot.request.ReservationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final UtilisateurRepository utilisateurRepository;
    private final TerrainRepository terrainRepository;


    public ReservationDto getReservationById(Integer reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(() -> new ResourceNotFoundException("Reservation introuvable"));
        return reservationMapper.toDto(reservation);
    }

    public ReservationDto createReservation(ReservationRequest request, String userMail) {
        if (!request.dateDebut().isBefore(request.dateFin())) {
            throw new IllegalArgumentException("La date de début doit être antérieure à la date de fin.");
        }
        Utilisateur utilisateur = utilisateurRepository.findByMail(userMail).orElseThrow(()-> new ResourceNotFoundException("Utilisateur non existant"));
        Terrain terrain = terrainRepository.findById(request.terrainId()).orElseThrow(() -> new ResourceNotFoundException("Terrain introuvable"));

        int capaciteMax = terrain.getQuantite() != null ? terrain.getQuantite() : 0;

        int placesOccupees = reservationRepository.countPlacesOccupees(
                terrain.getId(),
                request.dateDebut(),
                request.dateFin()
        );

        int placesRestantes = capaciteMax - placesOccupees;

        if (request.reservation() > placesRestantes) {
            throw new IllegalStateException(
                    "Capacité insuffisante sur ce créneau. Places restantes : " + Math.max(0, placesRestantes)
            );
        }

        Reservation nouvelleReservation = new Reservation();
        nouvelleReservation.setUtilisateur(utilisateur);
        nouvelleReservation.setTerrain(terrain);
        nouvelleReservation.setReservation(request.reservation());
        nouvelleReservation.setDateDebut(request.dateDebut());
        nouvelleReservation.setDateFin(request.dateFin());
        Reservation savedReservation = reservationRepository.save(nouvelleReservation);


        return reservationMapper.toDto(savedReservation);

    }

    public List<ReservationDto> getAllReservations(){
        return reservationRepository.findAll().stream().map(reservationMapper::toDto).toList();
    }

    @Transactional
    public ReservationDto updateReservation(
            Integer reservationId,
            ReservationRequest request,
            String userEmail
    ) {
        // 1. Cohérence des dates -> 400 Bad Request
        if (!request.dateDebut().isBefore(request.dateFin())) {
            throw new IllegalArgumentException("La date de début doit être antérieure à la date de fin.");
        }

        // 2. Récupération de la réservation existante -> 404 Not Found
        Reservation existing = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation introuvable : " + reservationId));

        // 3. Contrôle propriétaire (anti-IDOR) -> 403 Forbidden
        if (!existing.getUtilisateur().getMail().equals(userEmail)) {
            throw new AccessDeniedException("Vous ne pouvez modifier que vos propres réservations.");
        }

        // 4. Récupération simple du terrain -> 404 Not Found
        Terrain terrain = terrainRepository.findById(request.terrainId())
                .orElseThrow(() -> new ResourceNotFoundException("Terrain introuvable : " + request.terrainId()));

        int capaciteMax = terrain.getQuantite() != null ? terrain.getQuantite() : 0;

        // 5. Places prises par les autres réservations sur le créneau
        int placesOccupees = reservationRepository.countPlacesOccupeesExcludingId(
                terrain.getId(),
                existing.getId(),
                request.dateDebut(),
                request.dateFin()
        );

        int placesRestantes = capaciteMax - placesOccupees;

        // 6. Contrôle de capacité -> 409 Conflict
        if (request.reservation() > placesRestantes) {
            throw new IllegalStateException(
                    "Capacité insuffisante sur ce créneau. Places restantes : " + Math.max(0, placesRestantes)
            );
        }

        // 7. Mise à jour et réponse
        existing.setTerrain(terrain);
        existing.setReservation(request.reservation());
        existing.setDateDebut(request.dateDebut());
        existing.setDateFin(request.dateFin());

        return reservationMapper.toDto(reservationRepository.save(existing));
    }

    @Transactional(readOnly = true)
    public List<ReservationDto> getReservationsByEmail(String email) {
        return reservationRepository.findReservationsByUtilisateur_Mail(email)
                .stream()
                .map(reservationMapper::toDto)
                .toList();
    }


    public void deleteReservation(Integer reservationId){
        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(()-> new ResourceNotFoundException("Reservation introuvable"));
        reservationRepository.delete(reservation);
    }


}
