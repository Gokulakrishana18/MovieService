package com.example.bookMyMovie.Book_My_Movie.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class MovieServiceResponse {
   private List<MovieRequestDTO> content;



}
