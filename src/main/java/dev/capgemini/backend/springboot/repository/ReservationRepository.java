package dev.capgemini.backend.springboot.repository;

import dev.capgemini.backend.springboot.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Integer> {

    @Query("""
        SELECT COALESCE(SUM(r.reservation), 0)
        FROM Reservation r
        WHERE r.terrain.id = :terrainId
          AND r.dateDebut < :dateFin
          AND r.dateFin > :dateDebut
    """)
    Integer countPlacesOccupees(
            @Param("terrainId") Integer terrainId,
            @Param("dateDebut") LocalDateTime dateDebut,
            @Param("dateFin") LocalDateTime dateFin
    );

    @Query("""
    SELECT COALESCE(SUM(r.reservation), 0)
    FROM Reservation r
    WHERE r.terrain.id = :terrainId
      AND r.id <> :excludeId
      AND r.dateDebut < :dateFin
      AND r.dateFin > :dateDebut
""")
    int countPlacesOccupeesExcludingId(
            @Param("terrainId") Integer terrainId,
            @Param("excludeId") Integer excludeId,
            @Param("dateDebut") LocalDateTime dateDebut,
            @Param("dateFin") LocalDateTime dateFin
    );

    List<Reservation> findReservationsByUtilisateur_Mail(String utilisateurMail);
}
