
package pl.wsb.kino.screening.repository;

import pl.wsb.kino.screening.entity.Screening;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class ScreeningRepositoryTest {

    @Autowired
    private ScreeningRepository screeningRepository;

    @Test
    @DisplayName("P1 - wyszukiwanie seansów według gatunku filmu")
    void shouldFindScreeningsByMovieGenre() {

        List<Screening> screenings =
                screeningRepository.findByMovie_GenreOrderByStartTimeAsc("Sci-Fi");

        assertFalse(screenings.isEmpty());

        for (Screening screening : screenings) {
            assertEquals("Sci-Fi", screening.getMovie().getGenre());
        }

        for (int i = 1; i < screenings.size(); i++) {
            assertFalse(
                    screenings.get(i).getStartTime()
                            .isBefore(screenings.get(i - 1).getStartTime())
            );
        }
    }
}
