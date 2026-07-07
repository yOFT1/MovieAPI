package com.moviesapi.moviesapi.ServiceLayers;

import java.util.List;
import java.util.Set;
import java.util.Optional;
import java.util.HashSet;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.moviesapi.moviesapi.Exceptions.ResourceNotFoundException;
import com.moviesapi.moviesapi.entities.Actor;
import com.moviesapi.moviesapi.entities.Genre;
import com.moviesapi.moviesapi.entities.Movie;
import com.moviesapi.moviesapi.repositories.ActorRepository;
import com.moviesapi.moviesapi.repositories.GenreRepository;
import com.moviesapi.moviesapi.repositories.MovieRepository;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;

    // Constructor injection for repositories
    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
        this.genreRepository = genreRepository;
    }

    // Method to create a new movie
    @Transactional
    public Movie createMovie(Movie movie) {
        if (movieRepository.findByNameIgnoreCase(movie.getName()).isPresent()) {
            throw new IllegalStateException("Movie with name '" + movie.getName() + "' already exists");
        }

        Set<Actor> managedActors = new HashSet<>();
        for (Actor actor : movie.getActors()) {
            Actor managedActor = actorRepository.findById(actor.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id: " + actor.getId()));
            managedActors.add(managedActor);
        }
        movie.setActors(managedActors);

        Set<Genre> managedGenres = new HashSet<>();
        for (Genre genre : movie.getGenres()) {
            Genre managedGenre = genreRepository.findById(genre.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id: " + genre.getId()));
            managedGenres.add(managedGenre);
        }
        movie.setGenres(managedGenres);

        return movieRepository.save(movie);
    }

    // Method to get a movie by its ID
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    // Method to delete a movie by its ID
    public void deleteMovieById(Long id, boolean force) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));

        // Check if the movie is associated with any genres or actors
        if (!force && (!movie.getGenres().isEmpty() || !movie.getActors().isEmpty())) {
            throw new IllegalStateException("Cannot delete movie tied to genres or actors");
        }

        movieRepository.deleteById(id);
    }

    // Method to get all movies with pagination
    public Page<Movie> getAllMovies(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }

    // Method to update a movie by its ID
    public Movie updateMovie(Long id, Movie movieDetails) {
        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));

        if (movieDetails.getName() != null) {
            existingMovie.setName(movieDetails.getName());
        }
        if (movieDetails.getReleaseYear() != null) {
            existingMovie.setReleaseYear(movieDetails.getReleaseYear());
        }
        if (movieDetails.getGenres() != null) {
            existingMovie.setGenres(movieDetails.getGenres());
        }
        if (movieDetails.getActors() != null) {
            existingMovie.setActors(movieDetails.getActors());
        }

        return movieRepository.save(existingMovie);
    }

    // Method to get a movie by its name
    public Optional<Movie> getMovieByName(String name) {
        return movieRepository.findByName(name);
    }

    // Method to find movies by genre ID with pagination
    public Page<Movie> findMoviesByGenreId(Long genreId, Pageable pageable) {
        return movieRepository.findByGenreId(genreId, pageable);
    }

    // Method to find movies by actor ID with pagination
    public Page<Movie> findMoviesByActorId(Long actorId, Pageable pageable) {
        return movieRepository.findByActorId(actorId, pageable);
    }

    // Method to find movies by release year with pagination
    public Page<Movie> findMoviesByReleaseYear(Integer releaseYear, Pageable pageable) {
        return movieRepository.findByReleaseYear(releaseYear, pageable);
    }

    // Method to get actors associated with a specific movie
    public Set<Actor> getActorsByMovieId(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + movieId));
        return movie.getActors();
    }

    // Method to find movies by release year
    public List<Movie> findMoviesByReleaseYear(Integer releaseYear) {
        return movieRepository.findByReleaseYear(releaseYear);
    }

    // Method to search movies by title
    public List<Movie> searchMoviesByTitle(String title) {
        return movieRepository.findByNameContainingIgnoreCase(title);
    }
}