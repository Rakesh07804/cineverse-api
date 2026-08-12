package com.cineverse.cineverse.repository;

import com.cineverse.cineverse.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}