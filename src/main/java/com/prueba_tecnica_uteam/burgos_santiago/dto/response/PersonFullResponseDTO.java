package com.prueba_tecnica_uteam.burgos_santiago.dto.response;

import java.util.List;

import com.prueba_tecnica_uteam.burgos_santiago.model.Movie;
import com.prueba_tecnica_uteam.burgos_santiago.model.Person;

public record PersonFullResponseDTO(
  Long id,
  String firstName,
  String lastName,
  String birthDate,
  boolean hasInsurance,
  List<Movie> favouriteMovies){

  public PersonFullResponseDTO(Person person){
    this(
      person.getId(),
      person.getFirstName(),
      person.getLastName(),
      person.getBirthdate().toString(),
      person.isHasInsurance(),
      person.getFavouriteMovies()
    );
  }
}
