package dev.capgemini.backend.springboot.mapper;

import dev.capgemini.backend.springboot.dto.ReservationDto;
import dev.capgemini.backend.springboot.dto.TerrainDto;
import dev.capgemini.backend.springboot.dto.UtilisateurDto;
import dev.capgemini.backend.springboot.entity.Reservation;
import dev.capgemini.backend.springboot.request.CreateReservationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReservationMapper {

    public final UtilisateurMapper utilisateurMapper;
    public final TerrainMapper terrainMapper;

    public ReservationDto toDto(Reservation entity){
        if(entity==null){
            return  null;
        }
        UtilisateurDto  utilisateurDto=null;
        if(entity.getUtilisateur()!=null) {
            utilisateurDto=utilisateurMapper.toDto(entity.getUtilisateur());
        }
        TerrainDto terrainDto=null;
        if (entity.getTerrain()!=null){
            terrainDto=terrainMapper.toDto(entity.getTerrain());
        }
        return new ReservationDto(
                entity.getId(),
                utilisateurDto,
                terrainDto,
                entity.getReservation(),
                entity.getDateDebut(),
                entity.getDateFin()
        );
    }


    public Reservation toEntity(CreateReservationRequest dto) {
        if (dto == null) {
            return null;
        }
        Reservation reservation = new Reservation();
        reservation.setReservation(dto.reservation() != null ? dto.reservation() : 1);
        reservation.setDateDebut(dto.dateDebut());
        reservation.setDateFin(dto.dateFin());
        return reservation;
    }

}
