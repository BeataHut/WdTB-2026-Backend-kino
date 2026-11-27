package pl.wsb.kino.screening.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "screening")
public class Screening {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "hall_number")
    private Integer hallNumber;

    @Column(name = "available_seats")
    private Integer availableSeats;

    @Column(name = "ticket_price", nullable = false, precision = 8, scale = 2)
    private BigDecimal ticketPrice;

    @Column(name = "language")
    private String language;

    public Screening() {
    }
}