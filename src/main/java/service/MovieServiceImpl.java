package com.cineverse.cineverse.service;

import com.cineverse.cineverse.entity.Movie;
import com.cineverse.cineverse.exception.MovieNotFoundException;
import com.cineverse.cineverse.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    // Constructor Injection
    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() ->
                        new MovieNotFoundException(
                                "Movie not found with id: " + id
                        )
                );
    }

    @Override
    public Movie updateMovie(Long id, Movie movie) {

        Movie existingMovie = getMovieById(id);

        existingMovie.setTitle(movie.getTitle());
        existingMovie.setGenre(movie.getGenre());
        existingMovie.setLanguage(movie.getLanguage());
        existingMovie.setReleaseYear(movie.getReleaseYear());
        existingMovie.setRating(movie.getRating());
        existingMovie.setDuration(movie.getDuration());
        existingMovie.setDirector(movie.getDirector());

        return movieRepository.save(existingMovie);
    }

    @Override
    public void deleteMovie(Long id) {
        Movie movie = getMovieById(id);
        movieRepository.delete(movie);
    }

    @Override
    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    @Override
    public List<Movie> getMoviesByLanguage(String language) {
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getLanguage().equalsIgnoreCase(language))
                .toList();
    }

    @Override
    public List<Movie> getMoviesByDirector(String director) {
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getDirector().equalsIgnoreCase(director))
                .toList();
    }

    @Override
    public List<Movie> getMoviesByRating(Double rating) {
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getRating().equals(rating))
                .toList();
    }

    @Override
    public List<Movie> getMoviesByYear(Integer year) {
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getReleaseYear().equals(year))
                .toList();
    }

    // Pagination and Sorting
    @Override
    public Page<Movie> getMoviesPaginated(
            int page,
            int size,
            String sortBy,
            String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return movieRepository.findAll(pageable);
    }
}