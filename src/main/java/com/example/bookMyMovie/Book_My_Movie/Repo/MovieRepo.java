package com.example.bookMyMovie.Book_My_Movie.Repo;

import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepo extends JpaRepository<Movie,Long> {

    public Movie findByTitle(String name);

    boolean existsByTitle(String title);

    @Query("""
            select DISTINCT m from Movie m 
            WHERE LOWER(m.title) like LOWER(CONCAT('%',:value,'%'))
            OR LOWER(m.genre)  like LOWER(CONCAT('%',:value,'%')) 
            OR LOWER(m.director) like LOWER(CONCAT('%',:value,'%'))
            """)
    List<Movie> fetchMoviesBySearch(@Param("value") String value);
}
