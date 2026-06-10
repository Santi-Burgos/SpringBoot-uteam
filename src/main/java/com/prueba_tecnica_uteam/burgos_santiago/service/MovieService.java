package com.prueba_tecnica_uteam.burgos_santiago.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.prueba_tecnica_uteam.burgos_santiago.dto.request.MovieDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.MovieResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.PersonFullResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.exception.PersonNotFoundException;
import com.prueba_tecnica_uteam.burgos_santiago.exception.ValidationException;
import com.prueba_tecnica_uteam.burgos_santiago.mapper.MovieMapper;
import com.prueba_tecnica_uteam.burgos_santiago.model.Movie;
import com.prueba_tecnica_uteam.burgos_santiago.model.Person;
import com.prueba_tecnica_uteam.burgos_santiago.repository.PersonRepository;

@Service
public class MovieService {

  private final PersonRepository personRepository;

  @Value("${person.movies.max-limit}")
  private int maxMovies;

  public MovieService(PersonRepository personRepository) {
    this.personRepository = personRepository;
  }

  public List<MovieResponseDTO> getMovies(Long personId) {
    Optional<Person> person = personRepository.findById(personId);
    if(person.isEmpty()){
      throw new PersonNotFoundException("Person con el id: " + personId + "No encontrada");
    };
    Person existing = person.get();

    return existing.getFavouriteMovies()
      .stream()
      .map(MovieResponseDTO::new)
      .toList();
  }

  public PersonFullResponseDTO addMovie(Long personId, MovieDTO movieDTO) {
    Optional<Person> foundPerson = personRepository.findById(personId);

    if(foundPerson.isEmpty()){
      throw new PersonNotFoundException("Person con el id: " + personId + "No encontrada");
    };
    
    Person person = foundPerson.get();
    List<Movie> movies = person.getFavouriteMovies();

    if (movies.size() >= maxMovies) {
      throw new ValidationException("No se pueden agregar más películas. El límite máximo es " + maxMovies);
    }

    movies.add(MovieMapper.toEntity(movieDTO));
    person.setFavouriteMovies(movies);

    personRepository.save(person);
    return new PersonFullResponseDTO(person);
  }

  public PersonFullResponseDTO removeMovie(Long personId, String movieTitle) {
    Optional<Person> foundPerson = personRepository.findById(personId);
    if(foundPerson.isEmpty()){
      throw new PersonNotFoundException("Person con el id: " + personId + "No encontrada");
    };
    
    Person person = foundPerson.get();
    List<Movie> movies = person.getFavouriteMovies();

    movies.removeIf(m -> m.getMovieTitle().toLowerCase().equalsIgnoreCase(movieTitle.toLowerCase()));
    person.setFavouriteMovies(movies);

    personRepository.save(person);
    return new PersonFullResponseDTO(person);
  }
}
