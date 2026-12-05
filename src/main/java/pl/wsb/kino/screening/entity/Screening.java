package pl.wsb.kino.screening.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import pl.wsb.kino.movie.entity.Movie;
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
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    public Screening() {
    }
    public Screening(LocalDateTime startTime, Integer hallNumber,
                     Integer availableSeats, BigDecimal ticketPrice,
                     String language, Movie movie) {
        this.startTime = startTime;
        this.hallNumber = hallNumber;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
        this.language = language;
        this.movie = movie;
    }
    public Movie getMovie() {
        return movie;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }
}