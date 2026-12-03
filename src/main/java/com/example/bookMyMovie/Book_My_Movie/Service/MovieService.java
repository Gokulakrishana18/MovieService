package com.example.bookMyMovie.Book_My_Movie.Service;

import com.example.bookMyMovie.Book_My_Movie.DTO.MovieRequestDTO;
import com.example.bookMyMovie.Book_My_Movie.DTO.MovieServiceResponse;
import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public interface MovieService {

    public MovieRequestDTO addTheMovie(@Valid MovieRequestDTO movieRequestDTO);
    public List<MovieRequestDTO> addListMovie(@Valid List<@Valid MovieRequestDTO> movieRequestDTOList);

    public MovieServiceResponse findTheMovieByName(String name, String language);

    public MovieServiceResponse findAllMovie();

    public MovieServiceResponse findMovieById(Long id);

    public MovieServiceResponse findMovieByValue(String value);

    public MovieRequestDTO addMovie(MovieRequestDTO movieRequestDTO, MultipartFile poster) throws IOException;
}
