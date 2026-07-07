package com.moviesapi.moviesapi.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.moviesapi.moviesapi.ServiceLayers.GenreService;
import com.moviesapi.moviesapi.entities.Genre;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import java.util.Optional;

@RestController
@RequestMapping("/api/genres")
public class GenreController {
    private final GenreService genreService;

    // Constructor injection for GenreService
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // Endpoint to create a new genre
    @PostMapping
    public ResponseEntity<Genre> createGenre(@Valid @RequestBody Genre genre) {
        return new ResponseEntity<>(genreService.createGenre(genre), HttpStatus.CREATED);
    }

    // Endpoint to get a genre by its ID
    @GetMapping("/{id}")
    public ResponseEntity<Genre> getGenreById(@PathVariable Long id) {
        Optional<Genre> genre = genreService.getGenreById(id);
        return genre.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Endpoint to delete a genre by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        genreService.deleteGenreById(id, force);
        return ResponseEntity.noContent().build();
    }

    // Endpoint to get all genres with pagination
    @GetMapping
    public ResponseEntity<Page<Genre>> getAllGenres(@RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "10") int size) {
        if (page < 0 || size > 100 || size <= 0) {
            throw new IllegalArgumentException("Invalid pagination parameters");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<Genre> genres = genreService.getAllGenres(pageable);
        return ResponseEntity.ok(genres);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    // Endpoint to update a genre by its ID
    @PatchMapping("/{id}")
    public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @Valid @RequestBody Genre genreDetails) {
        Genre updatedGenre = genreService.updateGenre(id, genreDetails);
        return ResponseEntity.ok(updatedGenre);
    }
}