package com.moviesapi.moviesapi.controllers;

import com.moviesapi.moviesapi.entities.Actor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Set;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.moviesapi.moviesapi.ServiceLayers.MovieService;
import com.moviesapi.moviesapi.entities.Movie;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/api/movies")
public class MovieController {
    private final MovieService movieService;

    // Constructor injection for MovieService
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Endpoint to create a new movie
    @PostMapping
    public ResponseEntity<Movie> createMovie(@Valid @RequestBody Movie movie) {
        return new ResponseEntity<>(movieService.createMovie(movie), HttpStatus.CREATED);
    }

    // Endpoint to get a movie by its ID
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        Optional<Movie> movie = movieService.getMovieById(id);
        return movie.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Endpoint to delete a movie by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        movieService.deleteMovieById(id, force);
        return ResponseEntity.noContent().build();
    }

    // Endpoint to get all movies with optional filters for year, actor, and genre
    @GetMapping
    public ResponseEntity<Page<Movie>> getAllMovies(@RequestParam(required = false) Integer year,
                                                    @RequestParam(required = false) Long actor,
                                                    @RequestParam(required = false) Long genre,
                                                    @RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "10") int size) {
        if (page < 0 || size > 100 || size <= 0) {
            throw new IllegalArgumentException("Invalid pagination parameters");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<Movie> movies;
        if (year != null) {
            movies = movieService.findMoviesByReleaseYear(year, pageable);
        } else if (actor != null) {
            movies = movieService.findMoviesByActorId(actor, pageable);
        } else if (genre != null) {
            movies = movieService.findMoviesByGenreId(genre, pageable);
        } else {
            movies = movieService.getAllMovies(pageable);
        }
        return ResponseEntity.ok(movies);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    // Endpoint to update a movie by its ID
    @PatchMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @Valid @RequestBody Movie movieDetails) {
        Movie updatedMovie = movieService.updateMovie(id, movieDetails);
        return ResponseEntity.ok(updatedMovie);
    }

    // Endpoint to get a movie by its name
    @GetMapping("/name/{name}")
    public ResponseEntity<Movie> getMovieByName(@PathVariable String name) {
        Optional<Movie> movie = movieService.getMovieByName(name);
        return movie.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Endpoint to get all actors associated with a specific movie
    @GetMapping("/{movieId}/actors")
    public ResponseEntity<Set<Actor>> getActorsByMovieId(@PathVariable Long movieId) {
        Set<Actor> actors = movieService.getActorsByMovieId(movieId);
        return ResponseEntity.ok(actors);
    }

    // Endpoint to search movies by title
    @GetMapping("/search")
    public ResponseEntity<List<Movie>> searchMoviesByTitle(@RequestParam String title) {
        List<Movie> movies = movieService.searchMoviesByTitle(title);
        return ResponseEntity.ok(movies);
    }
}