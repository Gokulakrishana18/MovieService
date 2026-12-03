package com.example.bookMyMovie.Book_My_Movie.Service.Impl;

import com.example.bookMyMovie.Book_My_Movie.DTO.MovieRequestDTO;
import com.example.bookMyMovie.Book_My_Movie.DTO.MovieServiceResponse;
import com.example.bookMyMovie.Book_My_Movie.Model.Movie;
import com.example.bookMyMovie.Book_My_Movie.Repo.MovieRepo;
import com.example.bookMyMovie.Book_My_Movie.Service.ImageStorageService;
import com.example.bookMyMovie.Book_My_Movie.Service.MovieService;
import jakarta.validation.Valid;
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
    public MovieRequestDTO addTheMovie(@Valid MovieRequestDTO movieRequestDTO) {

            Movie movieDetails =new Movie();
            movieDetails.setTitle(movieRequestDTO.getTitle());
            movieDetails.setDescription(movieRequestDTO.getDescription());
            movieDetails.setLanguage(movieRequestDTO.getLanguage());
            movieDetails.setGenre(movieRequestDTO.getGenre());
            movieDetails.setDuration(movieRequestDTO.getDuration());
            movieDetails.setDirector(movieRequestDTO.getDirector());
            movieDetails.setCast(movieRequestDTO.getCast());
            movieDetails.setPosterUrl(movieRequestDTO.getPosterUrl());
            movieDetails.setCertificate(movieRequestDTO.getCertificate());
            movieDetails.setReleaseDate(movieRequestDTO.getReleaseDate());
            movieDetails.setRating(movieRequestDTO.getRating());
            movieRepo.save(movieDetails);
        return modelMapper.map(movieDetails,MovieRequestDTO.class);
    }

    @Override
    public List<MovieRequestDTO> addListMovie(List<MovieRequestDTO> movieRequestDTOList) {
        List<Movie> movieList = movieRequestDTOList.stream()
                  .map(m->modelMapper.map(m,Movie.class))
                .toList();

            List<Movie>savedMovies = movieRepo.saveAll(movieList);


        return savedMovies.stream()
                .map(m->modelMapper.map(m,MovieRequestDTO.class))
                .toList();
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
    public MovieRequestDTO addMovie(MovieRequestDTO movieRequestDTO, MultipartFile poster)throws IOException {

        Movie movie = modelMapper.map(movieRequestDTO,Movie.class);
        if (movieRepo.existsByTitle(movie.getTitle())) {
            throw new IllegalStateException("Movie already exists");
        }

        if (poster != null && !poster.isEmpty()) {
            String posterUrl = imageStorageService.storeImage(poster);
            movie.setPosterUrl(posterUrl);
        }
  movie.setReleaseDate(LocalDate.now());
      Movie savedMovie =  movieRepo.save(movie);
        return modelMapper.map(savedMovie,MovieRequestDTO.class);
    }
}
