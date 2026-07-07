package com.moviesapi.moviesapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.moviesapi.moviesapi.entities.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
    // Method to find a genre by its name
    Optional<Genre> findByName(String name);
    Optional<Genre> findByNameIgnoreCase(String name);
}