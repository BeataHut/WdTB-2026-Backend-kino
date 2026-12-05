
package pl.wsb.kino.screening.repository;

import pl.wsb.kino.screening.entity.Screening;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class ScreeningRepositoryTest {

    @Autowired
    private ScreeningRepository screeningRepository;

    @Test
    @DisplayName("P2 - wyszukiwanie seansów z ceną biletu poniżej 33 zł")
    void shouldFindScreeningsCheaperThan33() {
        List<Screening> screenings =
                screeningRepository.findScreeningsCheaperThan(new BigDecimal("33.00"));

        assertEquals(2, screenings.size());
    }
}
