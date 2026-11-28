package com.example.bookMyMovie.Book_My_Movie.controller;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/admin/movies")
@Slf4j
public class MovieControllerV2 {


    private final MovieService movieService;

    private MovieControllerV2(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping("/addMovie")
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

   // @PostMapping
    public ResponseEntity<String> AddListMovie(@Valid @RequestBody List<Movie> movie) {
        if (movie != null) {
            System.out.println("Movie :" + movie.toString());
            Movie movieResponse = movieService.addListMovie(movie);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("🎬 Movie added successfully ✅");
        } else {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Movie not could be empty🙅‍♂️😒");
        }
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Movie> addMovie(
            @RequestPart("movie") String movieJson,
            @RequestPart(value = "poster", required = false) MultipartFile poster
    ) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Movie movie = objectMapper.readValue(movieJson, Movie.class);
        Movie savedMovie = movieService.addMovie(movie, poster);
        return ResponseEntity.ok(savedMovie);
    }

    @PostMapping(
            value = "/test-upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> testUpload(
            @RequestPart("poster") MultipartFile poster
    ) {
        return ResponseEntity.ok("File received: " + poster.getOriginalFilename());
    }


}
