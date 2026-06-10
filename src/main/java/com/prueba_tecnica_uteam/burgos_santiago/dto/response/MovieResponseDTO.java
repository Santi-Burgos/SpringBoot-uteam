package com.prueba_tecnica_uteam.burgos_santiago.dto.response;

import com.prueba_tecnica_uteam.burgos_santiago.model.Movie;

public record MovieResponseDTO(
  String movieTitle,
  String movieCategory
){
  public MovieResponseDTO(Movie movie){
    this(
      movie.getMovieTitle(), 
      movie.getMovieCategory()
    );
  }
} 