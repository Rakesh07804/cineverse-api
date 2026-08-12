package com.cineverse.cineverse.controller;

import com.cineverse.cineverse.entity.Movie;
import com.cineverse.cineverse.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Movie> createMovie(
            @Valid @RequestBody Movie movie) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movieService.createMovie(movie));
    }

    // GET ALL / PAGINATION / SORTING
    @GetMapping
    public ResponseEntity<?> getMovies(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        // If pagination or sorting parameters are provided
        if (page != null || size != null || sortBy != null) {

            int pageNumber = page != null ? page : 0;
            int pageSize = size != null ? size : 10;
            String sortField = sortBy != null ? sortBy : "id";

            return ResponseEntity.ok(
                    movieService.getMoviesPaginated(
                            pageNumber,
                            pageSize,
                            sortField,
                            sortDir
                    )
            );
        }

        // Normal GET all movies
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                movieService.getMovieById(id)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody Movie movie) {

        return ResponseEntity.ok(
                movieService.updateMovie(id, movie)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(
            @PathVariable Long id) {

        movieService.deleteMovie(id);

        return ResponseEntity.noContent().build();
    }

    // GET BY GENRE
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Movie>> getMoviesByGenre(
            @PathVariable String genre) {

        return ResponseEntity.ok(
                movieService.getMoviesByGenre(genre)
        );
    }

    // GET BY LANGUAGE
    @GetMapping("/language/{language}")
    public ResponseEntity<List<Movie>> getMoviesByLanguage(
            @PathVariable String language) {

        return ResponseEntity.ok(
                movieService.getMoviesByLanguage(language)
        );
    }

    // GET BY DIRECTOR
    @GetMapping("/director/{director}")
    public ResponseEntity<List<Movie>> getMoviesByDirector(
            @PathVariable String director) {

        return ResponseEntity.ok(
                movieService.getMoviesByDirector(director)
        );
    }

    // GET BY RATING
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<Movie>> getMoviesByRating(
            @PathVariable Double rating) {

        return ResponseEntity.ok(
                movieService.getMoviesByRating(rating)
        );
    }

    // GET BY YEAR
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Movie>> getMoviesByYear(
            @PathVariable Integer year) {

        return ResponseEntity.ok(
                movieService.getMoviesByYear(year)
        );
    }
}