package dev.capgemini.backend.springboot.controller;

import dev.capgemini.backend.springboot.dto.ReservationDto;
import dev.capgemini.backend.springboot.request.ReservationRequest;
import dev.capgemini.backend.springboot.security.CustomUserDetails;
import dev.capgemini.backend.springboot.service.reservation.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/v1/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping("/{reservationId}")
    public ResponseEntity<ReservationDto> getReservationById(@PathVariable Integer reservationId){
        ReservationDto reservationDto=reservationService.getReservationById(reservationId);
        return ResponseEntity.ok(reservationDto);
    }

    @GetMapping
    public ResponseEntity<List<ReservationDto>> getAllReservations(){
        return ResponseEntity.ok(reservationService.getAllReservations());
    }

    @PostMapping
    public ResponseEntity<ReservationDto> createReservation(@RequestBody ReservationRequest reservationRequest, @AuthenticationPrincipal CustomUserDetails currentUser){
        ReservationDto reservationDto=reservationService.createReservation(reservationRequest,currentUser.getMail());
        URI location = URI.create("/api/reservations/" + reservationDto.id());
        return  ResponseEntity.created(location).body(reservationDto);
    }

    @PutMapping("/{reservationId}")
    public ResponseEntity<ReservationDto> updateReservation(
            @PathVariable Integer reservationId,
            @RequestBody ReservationRequest request,
            @AuthenticationPrincipal CustomUserDetails currentUser
    ) {
        ReservationDto updated = reservationService.updateReservation(
                reservationId,
                request,
                currentUser.getUsername()
        );
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/me")
    public ResponseEntity<List<ReservationDto>> getMyReservations(
            @AuthenticationPrincipal CustomUserDetails currentUser) {
        List<ReservationDto> reservations =
                reservationService.getReservationsByEmail(currentUser.getMail());
        return ResponseEntity.ok(reservations);
    }

    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Integer reservationId){
        reservationService.deleteReservation(reservationId);
        return ResponseEntity.noContent().build();
    }




}
