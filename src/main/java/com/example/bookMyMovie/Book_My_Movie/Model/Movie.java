package com.example.bookMyMovie.Book_My_Movie.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    @NotEmpty(message = "Title not could be empty or null")
    private String title;             // Movie name
    @NotEmpty(message = "description not could be empty or null")
    private String description;       // Short plot or summary
    @ElementCollection
    @CollectionTable(name = "movie_languages", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "language")
    @NotEmpty(message = "At least one language must be mentioned")
    private List<String> language;          // e.g., English, Hindi, Tamil
    @NotEmpty(message = "genre should not be empty")
    private String genre;             // e.g., Action, Comedy
    @Positive(message = "Duration shouldn't be less than zero")
    private int duration;             // in minutes
    @NotNull(message = " Director name shouldn't be empty")
    private String director;          // Director name
    @NotNull(message = "Actors name shouldn't be empty")
    private String cast;              // Lead actors (comma-separated)
    private String posterUrl;         // URL for poster image
    private String certificate;       // U/A, A, PG, etc.
   // @NotNull(message = "ReleaseDate shouldn't be empty or null ")
    private LocalDate releaseDate;    // Optional: for upcoming filter
    private double rating;            // rating for this movie
}

