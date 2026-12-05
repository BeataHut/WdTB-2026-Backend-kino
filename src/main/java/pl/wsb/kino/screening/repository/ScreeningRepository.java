package pl.wsb.kino.screening.repository;

import pl.wsb.kino.screening.entity.Screening;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

    @Query("SELECT s FROM Screening s WHERE s.ticketPrice < :price")
    List<Screening> findScreeningsCheaperThan(BigDecimal price);
}