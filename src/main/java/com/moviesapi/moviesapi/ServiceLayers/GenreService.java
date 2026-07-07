package com.moviesapi.moviesapi.ServiceLayers;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.moviesapi.moviesapi.Exceptions.ResourceNotFoundException;
import com.moviesapi.moviesapi.entities.Genre;
import com.moviesapi.moviesapi.repositories.GenreRepository;

@Service
public class GenreService {
    private GenreRepository genreRepository;

    // Constructor injection for GenreRepository
    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    // Method to create a new genre
    public Genre createGenre(Genre genre) {
        if (genreRepository.findByNameIgnoreCase(genre.getName()).isPresent()) {
            throw new IllegalStateException("Genre with name '" + genre.getName() + "' already exists");
        }
        return genreRepository.save(genre);
    }

    // Method to get a genre by its ID
    public Optional<Genre> getGenreById(Long id) {
        return genreRepository.findById(id);
    }

    // Method to delete a genre by its ID
    public void deleteGenreById(Long id, boolean force) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + id));

        if (!force && !genre.getMovies().isEmpty()) {
            throw new IllegalStateException("Cannot delete Genre with relationships");
        }

        genreRepository.deleteById(id);
    }

    // Method to get all genres with pagination
    public Page<Genre> getAllGenres(Pageable pageable) {
        return genreRepository.findAll(pageable);
    }

    // Method to update a genre by its ID
    public Genre updateGenre(Long id, Genre genreDetails) {
        Genre existingGenre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + id));

        if (genreDetails.getName() != null) {
            existingGenre.setName(genreDetails.getName());
        }
        return genreRepository.save(existingGenre);
    }
}