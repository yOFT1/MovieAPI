package com.moviesapi.moviesapi.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.moviesapi.moviesapi.entities.Actor;


public interface ActorRepository extends JpaRepository<Actor, Long> {
    // Method to find a actor by its name
    List<Actor> findByNameIgnoreCaseContaining(String name);
    Optional<Actor> findByNameIgnoreCase(String name);
}