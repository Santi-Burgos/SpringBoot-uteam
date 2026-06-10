package com.prueba_tecnica_uteam.burgos_santiago.dto.response;

import java.time.LocalDate;

import com.prueba_tecnica_uteam.burgos_santiago.model.Person;

public record PersonSimpleResponseDTO(
  Long id,
  String firstName,
  String lastName,
  LocalDate birthdate,
  boolean hasInsurance
){
  public PersonSimpleResponseDTO(Person person){
    this(
      person.getId(),
      person.getFirstName(),
      person.getLastName(),
      person.getBirthdate(),
      person.isHasInsurance()
    );
  }
}
