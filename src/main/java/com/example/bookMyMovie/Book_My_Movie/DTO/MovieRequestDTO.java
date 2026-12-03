package com.example.bookMyMovie.Book_My_Movie.DTO;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequestDTO {

    @NotBlank(message = "Title should not be empty")
    private String title;

    @NotBlank(message = "Description should not be empty")
    private String description;

    @NotEmpty(message = "At least one language must be mentioned")
    private List<String> language;

    @NotBlank(message = "Genre should not be empty")
    private String genre;

    @Positive(message = "Duration must be greater than zero")
    private int duration;

    @NotBlank(message = "Director name should not be empty")
    private String director;

    @NotBlank(message = "Actor names should not be empty")
    private String cast;

    private String posterUrl;

    private String certificate;

    private LocalDate releaseDate;

    @NotNull(message = "Rating should not be null")
    @DecimalMin(value = "0.0", message = "Rating cannot be below 0")
    @DecimalMax(value = "10.0", message = "Rating cannot be above 10")
    private Double rating;
}