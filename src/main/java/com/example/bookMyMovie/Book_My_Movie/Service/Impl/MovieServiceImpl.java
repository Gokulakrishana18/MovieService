package com.example.bookMyMovie.Book_My_Movie.Service.Impl;

import com.example.bookMyMovie.Book_My_Movie.DTO.MovieRequestDTO;
import com.example.bookMyMovie.Book_My_Movie.DTO.MovieServiceResponse;
import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Repo.MovieRepo;
import com.example.bookMyMovie.Book_My_Movie.Service.ImageStorageService;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class MovieServiceImpl implements MovieService {

    private final MovieRepo movieRepo;

    private final ImageStorageService imageStorageService;

    public MovieServiceImpl(MovieRepo movieRepo, ImageStorageService imageStorageService) {
        this.movieRepo = movieRepo;
        this.imageStorageService =imageStorageService;
    }

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Movie addTheMovie(Movie movie) {
            Movie movieDetails =new Movie();
            movieDetails.setTitle(movie.getTitle());
            movieDetails.setDescription(movie.getDescription());
            movieDetails.setLanguage(movie.getLanguage());
            movieDetails.setGenre(movie.getGenre());
            movieDetails.setDuration(movie.getDuration());
            movieDetails.setDirector(movie.getDirector());
            movieDetails.setCast(movie.getCast());
            movieDetails.setPosterUrl(movie.getPosterUrl());
            movieDetails.setCertificate(movie.getCertificate());
            movieDetails.setReleaseDate(movie.getReleaseDate());
            movieDetails.setRating(movie.getRating());
            movieRepo.save(movieDetails);
            return movieDetails;
    }

    @Override
    public Movie addListMovie(List<Movie> movieList) {
        for(Movie movie:movieList){
            Movie movieDetails =new Movie();
            movieDetails.setTitle(movie.getTitle());
           // movieDetails.setTheaterId(movie.getTheaterId());
            movieDetails.setDescription(movie.getDescription());
            movieDetails.setLanguage(movie.getLanguage());
            movieDetails.setGenre(movie.getGenre());
            movieDetails.setDuration(movie.getDuration());
            movieDetails.setDirector(movie.getDirector());
            movieDetails.setCast(movie.getCast());
            movieDetails.setPosterUrl(movie.getPosterUrl());
            movieDetails.setCertificate(movie.getCertificate());
            movieDetails.setReleaseDate(movie.getReleaseDate());
            movieDetails.setRating(movie.getRating());
            movieRepo.save(movieDetails);
        }
        return null;
    }

    @Override
    public MovieServiceResponse findTheMovieByName(String name, String language) {

        Movie movie = movieRepo.findByTitle(name);
        MovieRequestDTO movieServiceResponse = modelMapper.map(movie,MovieRequestDTO.class);
        List<MovieRequestDTO> movieServiceResponseList = List.of(movieServiceResponse);
        return new MovieServiceResponse(movieServiceResponseList);
    }

    @Override
    public MovieServiceResponse findAllMovie() {
        List<Movie> movieList = movieRepo.findAll();
        List<MovieRequestDTO>movieRequestDTOList = movieList.stream()
                .map((movie) ->modelMapper.map(movie,MovieRequestDTO.class))
                .toList();
        return new MovieServiceResponse(movieRequestDTOList);
    }

    @Override
    public MovieServiceResponse findMovieById(Long id) {
        log.info("Inside the service class");
        Optional<Movie> movieDetails = movieRepo.findById(id);
        log.info("Movie Details :{}",movieDetails.stream().findFirst());
        return movieDetails
                .map(movie -> modelMapper.map(movie, MovieRequestDTO.class))
                .map(dto -> new MovieServiceResponse(List.of(dto)))
                .orElse(null);

    }

    @Override
    public MovieServiceResponse findMovieByValue(String value) {
        List<Movie>movies =movieRepo.fetchMoviesBySearch(value);
        List<MovieRequestDTO> movieServiceResponses = movies.stream()
                .map((m)->modelMapper.map(m,MovieRequestDTO.class))
                .toList();
        return new MovieServiceResponse(movieServiceResponses);
    }

    @Override
    public Movie addMovie(Movie movie, MultipartFile poster)throws IOException {

        if (movieRepo.existsByTitle(movie.getTitle())) {
            throw new IllegalStateException("Movie already exists");
        }

        if (poster != null && !poster.isEmpty()) {
            String posterUrl = imageStorageService.storeImage(poster);
            movie.setPosterUrl(posterUrl);
        }
  movie.setReleaseDate(LocalDate.now());
        return movieRepo.save(movie);
    }
}
