package com.example.bookMyMovie.Book_My_Movie.controller;

import com.example.bookMyMovie.Book_My_Movie.DTO.MovieServiceResponse;
import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public/movies")
@Slf4j
public class MovieController {

    private final MovieService movieService;

    private MovieController(MovieService movieService) {
        this.movieService = movieService;
    }


    @GetMapping("/name/{movieName}")
    public ResponseEntity<MovieServiceResponse> fetchTheMovieBasedOnTheName(@PathVariable String movieName,
                                                                            @RequestParam(required = false) String language) {
        MovieServiceResponse movie = movieService.findTheMovieByName(movieName, language);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(movie);
    }

    @GetMapping
    public ResponseEntity<MovieServiceResponse> fetchAllMovie() {
        MovieServiceResponse movieList = movieService.findAllMovie();
        log.info("Movie fetching done List of Movies:{}",movieList.getContent().size());
        return ResponseEntity.status(HttpStatus.OK)
                .body(movieList);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<MovieServiceResponse> fetchMovieById(@PathVariable Long id) {
        log.info("Get movie call by id :{}", id);
        MovieServiceResponse movieDetails = movieService.findMovieById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(movieDetails);
    }

    @GetMapping("/search/{query}")
    public ResponseEntity<MovieServiceResponse> fetchMovieBySearch(@PathVariable String query){
        log.info("Get Movie List by Movie name:{}", query);
        MovieServiceResponse movieList = movieService.findMovieByValue(query);
        return ResponseEntity.status(HttpStatus.OK)
                .body(movieList);
    }
}