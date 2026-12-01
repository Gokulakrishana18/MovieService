package com.example.bookMyMovie.Book_My_Movie.Service;

import com.example.bookMyMovie.Book_My_Movie.DTO.MovieServiceResponse;
import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public interface MovieService {

    public Movie addTheMovie(Movie movie);
    public Movie addListMovie(List<Movie> movie);

    public MovieServiceResponse findTheMovieByName(String name, String language);

    public MovieServiceResponse findAllMovie();

    public MovieServiceResponse findMovieById(Long id);

    public MovieServiceResponse findMovieByValue(String value);

    public Movie addMovie(Movie movie, MultipartFile poster) throws IOException;
}
