package com.prueba_tecnica_uteam.burgos_santiago.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public record CreatePersonDTO(
  @NotBlank
  String firstName,

  @NotBlank
  String lastName,


  @NotBlank
  String birthday,

  boolean hasInsurance,

  List<MovieDTO> favouriteMovies
){
  public CreatePersonDTO{
    if(favouriteMovies == null){
      favouriteMovies = List.of();
    }
  }


} 