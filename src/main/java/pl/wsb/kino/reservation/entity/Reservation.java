package pl.wsb.kino.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "customer_email")
    private String customerEmail;

    @Column(name = "number_of_tickets")
    private Integer numberOfTickets;

    @Column(name = "reservation_date")
    private LocalDateTime reservationDate;

    @Column(name = "payment_method")
    private String paymentMethod;

    public Reservation() {
    }
}