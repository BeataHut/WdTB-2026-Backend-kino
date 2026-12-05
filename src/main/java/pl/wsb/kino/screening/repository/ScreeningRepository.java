
package pl.wsb.kino.screening.repository;

import pl.wsb.kino.screening.entity.Screening;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

    // P1 - seanse filmów podanego gatunku, od najwcześniejszego
    List<Screening> findByMovie_GenreOrderByStartTimeAsc(String genre);

}
