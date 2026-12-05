
package pl.wsb.kino.movie.repository;

import pl.wsb.kino.movie.entity.Movie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

@DataJpaTest
class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;

    @Test
    @DisplayName("P2 - filmy mające seans w podanym okresie")
    void shouldFindMoviesWithScreeningsInPeriod() {

        LocalDateTime start = LocalDateTime.of(2026, 11, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2026, 11, 3, 0, 0);

        List<Movie> movies =
                movieRepository.findMoviesWithScreeningsInPeriod(start, end);

        assertFalse(movies.isEmpty());
    }
}
