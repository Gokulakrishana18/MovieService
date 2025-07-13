package com.example.bookMyMovie.Book_My_Movie.controller;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movie")
public class MovieController {

    private final MovieService movieService;

    private MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    public ResponseEntity<String> AddTheMovie(@Valid @RequestBody Movie movie) {
        if (movie != null) {
            System.out.println("Movie :" + movie.toString());
            Movie movieResponse = movieService.addTheMovie(movie);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("🎬 Movie added successfully ✅");
        } else {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Movie not could be empty🙅‍♂️😒");
        }
    }

    @GetMapping("/{movieName}")
    public ResponseEntity<Movie> fetchTheMovieBasedOnTheName(@PathVariable String movieName,
                                                             @RequestParam(required = false) String language) {
        Movie movie = movieService.findTheMovieByName(movieName,language);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(movie);
    }
}