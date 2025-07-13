package com.example.bookMyMovie.Book_My_Movie.Repo;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepo extends JpaRepository<Movie,Long> {

    public Movie findByTitle(String name);

}
