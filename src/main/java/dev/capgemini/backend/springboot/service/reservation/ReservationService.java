package dev.capgemini.backend.springboot.service.reservation;

import dev.capgemini.backend.springboot.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;



}
