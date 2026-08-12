package com.cineverse.cineverse.service;

import com.cineverse.cineverse.entity.Movie;
import org.springframework.data.domain.Page;

import java.util.List;

public interface MovieService {

    Movie createMovie(Movie movie);

    List<Movie> getAllMovies();

    Movie getMovieById(Long id);

    Movie updateMovie(Long id, Movie movie);

    void deleteMovie(Long id);

    List<Movie> getMoviesByGenre(String genre);

    List<Movie> getMoviesByLanguage(String language);

    List<Movie> getMoviesByDirector(String director);

    List<Movie> getMoviesByRating(Double rating);

    List<Movie> getMoviesByYear(Integer year);

    // Pagination and Sorting
    Page<Movie> getMoviesPaginated(int page, int size, String sortBy, String sortDir);
}