package com.moviesapi.moviesapi.ServiceLayers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.moviesapi.moviesapi.Exceptions.ResourceNotFoundException;
import com.moviesapi.moviesapi.entities.Actor;
import com.moviesapi.moviesapi.entities.Movie;
import com.moviesapi.moviesapi.repositories.ActorRepository;

@Service
public class ActorService {
    private ActorRepository actorRepository;

    // Constructor injection for ActorRepository
    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    // Method to create a new actor
    public Actor createActor(Actor actor) {
        if (actorRepository.findByNameIgnoreCase(actor.getName()).isPresent()) {
            throw new IllegalStateException("Actor with name '" + actor.getName() + "' already exists");
        }
        return actorRepository.save(actor);
    }

    // Method to get an actor by its ID
    public Optional<Actor> getActorById(Long id) {
        return actorRepository.findById(id);
    }

    // Method to delete an actor by its ID
    public void deleteActorById(Long id, boolean force) {
        Actor actor = actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id: " + id));

        // Check if the actor is associated with any movies
        if (!force && !actor.getMovies().isEmpty()) {
            throw new IllegalStateException("Cannot delete actor tied to movies");
        }

        actorRepository.deleteById(id);
    }

    // Method to update an actor by its ID
    public Actor updateActor(Long id, Actor actorDetails) {
        Actor existingActor = actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id: " + id));

        // Update actor details if provided
        if (actorDetails.getName() != null) {
            existingActor.setName(actorDetails.getName());
        }
        if (actorDetails.getBirthDate() != null) {
            existingActor.setBirthDate(actorDetails.getBirthDate());
        }

        return actorRepository.save(existingActor);
    }

    // Method to find actors by name (case-insensitive, partial matches)
    public List<Actor> findActorsByName(String name) {
        return actorRepository.findByNameIgnoreCaseContaining(name);
    }

    // Method to get all actors with pagination
    public Page<Actor> getAllActors(Pageable pageable) {
        return actorRepository.findAll(pageable);
    }

    // Method to get movies associated with a specific actor
    public List<Movie> getMoviesByActorId(Long actorId) {
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor with id " + actorId + " not found"));
        return new ArrayList<>(actor.getMovies()); // Assuming Actor has a getMovies method
    }
}