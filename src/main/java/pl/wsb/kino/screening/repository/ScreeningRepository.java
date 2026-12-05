
package pl.wsb.kino.screening.repository;

import pl.wsb.kino.screening.entity.Screening;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
}