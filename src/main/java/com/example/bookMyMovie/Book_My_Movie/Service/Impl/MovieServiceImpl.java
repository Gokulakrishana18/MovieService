package com.example.bookMyMovie.Book_My_Movie.Service.Impl;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Repo.MovieRepo;
import com.example.bookMyMovie.Book_My_Movie.Service.ImageStorageService;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import lombok.extern.slf4j.Slf4j;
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
    public Movie findTheMovieByName(String name,String language) {
        return movieRepo.findByTitle(name);
    }

    @Override
    public List<Movie> findAllMovie() {
        return movieRepo.findAll();
    }

    @Override
    public Movie findMovieById(Long id) {
        log.info("Inside the service class");
        Optional<Movie> movieDetails = movieRepo.findById(id);
        log.info("Movie Details :{}",movieDetails.stream().findFirst());
        if(!movieDetails.isEmpty()){
           return movieDetails.get();
        }
        else{
            return null;
        }
    }

    @Override
    public List<Movie> findMovieByValue(String value) {
        return movieRepo.fetchMoviesBySearch(value);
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
