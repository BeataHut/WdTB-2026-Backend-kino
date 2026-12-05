
package pl.wsb.kino.movie.repository;

import pl.wsb.kino.movie.entity.Movie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;

    @Test
    @DisplayName("P1 - wyszukiwanie filmów według gatunku")
    void shouldFindMoviesByGenre() {
        List<Movie> movies = movieRepository.findByGenre("Sci-Fi");

        assertEquals(2, movies.size());
    }
}
