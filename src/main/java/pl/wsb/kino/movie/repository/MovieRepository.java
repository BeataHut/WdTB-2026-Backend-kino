package pl.wsb.kino.movie.repository;

import pl.wsb.kino.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}