package com.prueba_tecnica_uteam.burgos_santiago.repository.mock;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.prueba_tecnica_uteam.burgos_santiago.model.Person;
import com.prueba_tecnica_uteam.burgos_santiago.repository.PersonRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DataLoader {
  private final PersonRepository repository;

  public DataLoader(PersonRepository repository) {
    this.repository = repository;
  }

  @PostConstruct
    public void init() {

    Person p1 = new Person();
    p1.setFirstName("Juan");
    p1.setLastName("Perez");
    p1.setBirthdate(LocalDate.of(1990, 05, 10));
    p1.setHasInsurance(true);
    p1.setFavouriteMovies(new ArrayList<>());

    Person p2 = new Person();
    p2.setFirstName("Maria");
    p2.setLastName("Gomez");
    p2.setBirthdate(LocalDate.of(1990, 05, 10));
    p2.setHasInsurance(true);
    p2.setFavouriteMovies(new ArrayList<>());

    Person p3 = new Person();
    p3.setFirstName("Carlos");
    p3.setLastName("Lopez");
    p3.setBirthdate(LocalDate.of(1990, 10, 10));
    p3.setHasInsurance(true);
    p3.setFavouriteMovies(new ArrayList<>());

    repository.save(p1);
    repository.save(p2);
    repository.save(p3);
  }
}