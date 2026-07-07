package com.moviesapi.moviesapi.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name cannot be null")
    @Size(min = 1, message = "Name cannot be empty")
    private String name;
    @NotNull(message = "releaseYear cannot be null")
    @Max(value = 2024, message = "Invalid releaseYear")
    @Min(value = 1888, message = "Invalid releaseYear")
    private Long releaseYear;
    @NotNull(message = "duration cannot be null")
    @Min(value = 1, message = "Movie cannot be shorter than 1 minute")
    private Long duration;

    // Getter and setter methods
    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setReleaseYear(Long releaseYear) {
        this.releaseYear = releaseYear;
    }
    public Long getReleaseYear() {
        return releaseYear;
    }
    public void setDuration(Long duration) {
        this.duration = duration;
    }
    public Long getDuration() {
        return duration;
    }

    // Many-to-many relationship with Genre
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();

    // Many-to-many relationship with Actor
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private Set<Actor> actors = new HashSet<>();

    // Getter and setter methods for genres and actors
    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }
    public Set<Genre> getGenres() {
        return genres;
    }
    public void setActors(Set<Actor> actors) {
        this.actors = actors;
    }
    public Set<Actor> getActors() {
        return actors;
    }
}