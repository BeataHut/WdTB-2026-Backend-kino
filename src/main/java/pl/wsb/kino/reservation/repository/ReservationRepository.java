package pl.wsb.kino.reservation.repository;

import pl.wsb.kino.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}