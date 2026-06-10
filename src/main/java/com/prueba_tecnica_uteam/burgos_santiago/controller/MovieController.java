package com.prueba_tecnica_uteam.burgos_santiago.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba_tecnica_uteam.burgos_santiago.dto.request.MovieDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.ApiResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.MovieResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.PersonFullResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.service.MovieService;

@RestController
@RequestMapping("/persons/{personId}/movies")
public class MovieController {

  private final MovieService movieService;

  public MovieController(MovieService movieService) {
    this.movieService = movieService;
  }

  @GetMapping
  public ApiResponseDTO<List<MovieResponseDTO>> getMovies(@PathVariable Long personId) {
    List<MovieResponseDTO> movies = this.movieService.getMovies(personId);
    return new ApiResponseDTO<>(true, movies, "Peliculas obtenidas exitosamente");
  }

  @PostMapping
  public ApiResponseDTO<PersonFullResponseDTO> addMovie(
    @PathVariable Long personId,
    @RequestBody MovieDTO movieDTO
  ){
    PersonFullResponseDTO addMovie = this.movieService.addMovie(personId, movieDTO);
    return new ApiResponseDTO<>(true, addMovie, "Pelicula añadida exitosamente");
  }

  @DeleteMapping("/{movieTitle}")
  public ApiResponseDTO<PersonFullResponseDTO> removeMovie(
    @PathVariable Long personId,
    @PathVariable String movieTitle
  ){
    PersonFullResponseDTO removeMovie = this.movieService.removeMovie(personId, movieTitle);
    return new ApiResponseDTO<>(true, removeMovie, "Pelicula añadida exitosamente");
  }
}
