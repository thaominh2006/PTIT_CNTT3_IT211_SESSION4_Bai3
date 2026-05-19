package ra.edu.bai3_session4;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class MovieController {
    public static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() { return movieId; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public double getRating() { return rating; }

        public void setMovieId(String movieId) { this.movieId = movieId; }
        public void setTitle(String title) { this.title = title; }
        public void setGenre(String genre) { this.genre = genre; }
        public void setRating(double rating) { this.rating = rating; }
    }

    private final List<Movie> movies = new ArrayList<>(Arrays.asList(
            new Movie("M001", "Inception", "Sci-Fi", 8.8),
            new Movie("M002", "Parasite", "Drama", 8.6),
            new Movie("M003", "Interstellar", "Sci-Fi", 8.7),
            new Movie("M004", "The Dark Knight", "Action", 9.0)
    ));

    // tình huống B: lọc theo thể loại - dùng @RequestParam
    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(
            @RequestParam(required = false) String genre) {

        if (genre == null || genre.trim().isEmpty()) {
            return movies; // không có genre -> trả về tất cả
        }

        return movies.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    // tình huống A: xem chi tiết phim - dùng @PathVariable
    @GetMapping("/movies/{movieId}")
    public ResponseEntity<Movie> getMovieById(@PathVariable String movieId) {
        return movies.stream()
                .filter(movie -> movie.getMovieId().equals(movieId))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
