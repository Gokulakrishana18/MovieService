package com.example.bookMyMovie.Book_My_Movie.controller;

import com.example.bookMyMovie.Book_My_Movie.DTO.MovieRequestDTO;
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
    public ResponseEntity<MovieRequestDTO> addTheMovie(@Valid @RequestBody MovieRequestDTO movieRequestDTO) {
        if (movieRequestDTO != null) {
            System.out.println("Movie :" + movieRequestDTO.toString());
            MovieRequestDTO movieResponse = movieService.addTheMovie(movieRequestDTO);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(movieResponse);
        } else {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }
    }
    @PostMapping("/addMultipleMovies")
    public ResponseEntity<List<MovieRequestDTO>> AddListMovie(@Valid @RequestBody List<@Valid MovieRequestDTO> movieRequestDTOList) {
        if (movieRequestDTOList != null) {
            System.out.println("Movie :" + movieRequestDTOList.toString());
           List<MovieRequestDTO> movieResponse = movieService.addListMovie(movieRequestDTOList);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(movieResponse);
        } else {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<MovieRequestDTO> addMovie(
            @RequestPart("movie") String movieJson,
            @RequestPart(value = "poster", required = false) MultipartFile poster
    ) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        MovieRequestDTO movie = objectMapper.readValue(movieJson, MovieRequestDTO.class);
        MovieRequestDTO savedMovie = movieService.addMovie(movie, poster);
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
