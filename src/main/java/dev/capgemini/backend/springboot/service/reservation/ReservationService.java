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
import dev.capgemini.backend.springboot.request.CreateReservationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    public ReservationDto createReservation(CreateReservationRequest newReservation) {
        Utilisateur utilisateur = utilisateurRepository.findById(newReservation.utilisateurId()).orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        Terrain terrain = terrainRepository.findById(newReservation.terrainId()).orElseThrow(() -> new ResourceNotFoundException("Terrain introuvable"));
        Reservation reservation = reservationMapper.toEntity(newReservation);
        reservation.setUtilisateur(utilisateur);
        reservation.setTerrain(terrain);
        Reservation savedReservation = reservationRepository.save(reservation);
        return reservationMapper.toDto(savedReservation);

    }

    public List<ReservationDto> getAllReservations(){
        return reservationRepository.findAll().stream().map(reservationMapper::toDto).toList();
    }


    public void deleteReservation(Integer reservationId){
        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(()-> new ResourceNotFoundException("Reservation introuvable"));
        reservationRepository.delete(reservation);
    }


}
