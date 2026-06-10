package com.prueba_tecnica_uteam.burgos_santiago.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.prueba_tecnica_uteam.burgos_santiago.dto.request.MovieDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.request.UpdatePersonDTO;
import com.prueba_tecnica_uteam.burgos_santiago.exception.ValidationException;

public class Person {
  Long id;
  String firstName;
  String lastName;
  LocalDate birthdate;
  boolean hasInsurance;
  List<Movie> favouriteMovies;

  public Person() {
    this.favouriteMovies = new ArrayList<>();
  }

  public Person(
      Long id,
      String firstName,
      String lastName,
      LocalDate birthdate,
      boolean hasInsurance,
      List<Movie> favouriteMovies) {
    this.setId(id);
    this.setFirstName(firstName);
    this.setLastName(lastName);
    this.setBirthdate(birthdate);
    this.setHasInsurance(hasInsurance);
    this.favouriteMovies = favouriteMovies != null ? favouriteMovies : new ArrayList<>();
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getId() {
    return id;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public LocalDate getBirthdate() {
    return birthdate;
  }

  public void setBirthdate(LocalDate birthdate) {
    this.birthdate = birthdate;
  }

  public boolean isHasInsurance() {
    return hasInsurance;
  }

  public void setHasInsurance(boolean hasInsurance) {
    this.hasInsurance = hasInsurance;
  }

  public List<Movie> getFavouriteMovies() {
    return favouriteMovies;
  }

  public void setFavouriteMovies(List<Movie> favouriteMovies) {
    this.favouriteMovies = favouriteMovies != null ? favouriteMovies : new ArrayList<>();
  }

  public void setFavouriteMoviesFromDto(List<MovieDTO> favouriteMoviesDto) {
    if (favouriteMoviesDto == null) {
      this.favouriteMovies = new ArrayList<>();
      return;
    }
    List<Movie> movies = favouriteMoviesDto.stream()
        .map(movie -> new Movie(movie.title(), movie.category()))
        .collect(Collectors.toList());
    setFavouriteMovies(movies);
  }

  public void merge(UpdatePersonDTO person) {
    if(person == null){ return; }

    if(person.firstName() != null){ 
      this.setFirstName(person.firstName());
    }

    if(person.lastName() != null){
      this.setLastName(person.lastName());
    }
    if(person.birthday() != null){
      try {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-M-yyyy");
        this.setBirthdate(LocalDate.parse(person.birthday(), formatter));
      } catch (DateTimeParseException e) {
        throw new ValidationException("Use el formato dd-MM-yyyy (ej. 05-11-1900)");
      }
    }
    if (person.hasInsurance() != null) {
      this.setHasInsurance(person.hasInsurance());
    }
    if (person.favouriteMovies() != null) {
      this.setFavouriteMoviesFromDto(person.favouriteMovies());
    }
  }
}
