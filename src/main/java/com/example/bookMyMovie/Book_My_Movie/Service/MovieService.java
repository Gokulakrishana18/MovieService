package com.example.bookMyMovie.Book_My_Movie.Service;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import org.springframework.stereotype.Service;

@Service
public interface MovieService {

    public Movie addTheMovie(Movie movie);

    public Movie findTheMovieByName(String name,String language);
}
