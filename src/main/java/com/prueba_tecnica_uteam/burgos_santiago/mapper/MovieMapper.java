package com.prueba_tecnica_uteam.burgos_santiago.mapper;

import com.prueba_tecnica_uteam.burgos_santiago.dto.request.MovieDTO;
import com.prueba_tecnica_uteam.burgos_santiago.model.Movie;
import java.util.List;
import java.util.stream.Collectors;

public class MovieMapper {
  public static Movie toEntity(MovieDTO movie) {
    if (movie == null) {
      return null;
    }
    return new Movie(movie.title(), movie.category());
  }

  public static List<Movie> toEntityList(List<MovieDTO> movies) {
    if (movies == null) {
      return List.of();
    }
    return movies.stream()
      .map(MovieMapper::toEntity)
      .collect(Collectors.toList());
  }
}
