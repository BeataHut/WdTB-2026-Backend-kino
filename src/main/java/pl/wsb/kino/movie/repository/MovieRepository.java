
package pl.wsb.kino.movie.repository;

import pl.wsb.kino.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    // P2 - filmy, które mają seans w podanym przedziale czasu
    @Query("""
            SELECT DISTINCT m
            FROM Movie m
            JOIN Screening s ON s.movie = m
            WHERE s.startTime >= :start
              AND s.startTime < :end
            """)
    List<Movie> findMoviesWithScreeningsInPeriod(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

}
