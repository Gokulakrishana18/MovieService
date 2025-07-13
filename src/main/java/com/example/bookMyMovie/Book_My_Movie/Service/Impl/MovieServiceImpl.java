package com.example.bookMyMovie.Book_My_Movie.Service.Impl;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Repo.MovieRepo;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import org.springframework.stereotype.Service;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepo movieRepo;

    public MovieServiceImpl(MovieRepo movieRepo) {
        this.movieRepo = movieRepo;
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
    public Movie findTheMovieByName(String name,String language) {
        return movieRepo.findByTitle(name);
    }
}
