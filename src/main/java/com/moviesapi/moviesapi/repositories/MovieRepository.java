package com.moviesapi.moviesapi.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.moviesapi.moviesapi.entities.Movie;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    // Method to find a movie by its name
    Optional<Movie> findByName(String name);

    // Method to find a movie by its name (case-insensitive)
    Optional<Movie> findByNameIgnoreCase(String name);

    // Custom query to find movies by genre ID with pagination
    @Query("SELECT m FROM Movie m JOIN m.genres g WHERE g.id = :genreId")
    Page<Movie> findByGenreId(@Param("genreId") Long genreId, Pageable pageable);

    // Custom query to find movies by actor ID with pagination
    @Query("SELECT m FROM Movie m JOIN m.actors a WHERE a.id = :actorId")
    Page<Movie> findByActorId(@Param("actorId") Long actorId, Pageable pageable);

    // Method to find movies by release year
    List<Movie> findByReleaseYear(Integer releaseYear);

    // Method to find movies by release year with pagination
    Page<Movie> findByReleaseYear(Integer releaseYear, Pageable pageable);

    // Method to search movies by title (case-insensitive)
    List<Movie> findByNameContainingIgnoreCase(String title);
}
