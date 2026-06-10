package com.prueba_tecnica_uteam.burgos_santiago.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import com.prueba_tecnica_uteam.burgos_santiago.dto.request.CreatePersonDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.request.UpdatePersonDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.PersonFullResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.PersonSimpleResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.exception.PersonNotFoundException;
import com.prueba_tecnica_uteam.burgos_santiago.exception.ValidationException;
import com.prueba_tecnica_uteam.burgos_santiago.mapper.MovieMapper;
import com.prueba_tecnica_uteam.burgos_santiago.model.Movie;
import com.prueba_tecnica_uteam.burgos_santiago.model.Person;
import com.prueba_tecnica_uteam.burgos_santiago.repository.PersonRepository;
import java.util.Comparator;

@Service
public class PersonService {
  private final PersonRepository repository;

  @Value("${person.movies.max-limit}")
  private int maxMovies;

  public PersonService(PersonRepository repository){
    this.repository = repository;
  }

  public List<PersonSimpleResponseDTO> getAllPersons(){
    List<Person> allPersons = repository.findAll();
    return allPersons.stream()
      .sorted(Comparator.comparing(Person::getLastName, Comparator.nullsLast(String::compareTo))
            .thenComparing(Person::getFirstName, Comparator.nullsLast(String::compareTo)))
      .map(PersonSimpleResponseDTO::new)
      .toList();
  }

  public List<PersonSimpleResponseDTO> findPersonByName(String name){
    if (name == null || name.isBlank()){
      return List.of();
    }

    return repository.findByName(name.trim())
      .stream()
      .map(PersonSimpleResponseDTO::new)
      .toList();
  }

  public PersonFullResponseDTO findPersonById(Long id){
    Optional<Person> findPersonById = repository.findById(id);
    if (findPersonById.isEmpty()){
      throw new PersonNotFoundException("Person con el id: " + id + "No encontrada");
    }
    return new PersonFullResponseDTO(findPersonById.get());
  }

  public PersonSimpleResponseDTO createPerson(CreatePersonDTO data){
    Person person = new Person();

    person.setFirstName(data.firstName());
    person.setLastName(data.lastName());
    try{
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-M-yyyy");
      person.setBirthdate(LocalDate.parse(data.birthday(), formatter));
    }catch (DateTimeParseException e){
      throw new ValidationException("Formato de fecha inválido. Use el formato dd-MM-yyyy (ej. 05-11-1900)");
    }
    person.setHasInsurance(data.hasInsurance());

    if (data.favouriteMovies() != null){
      if (data.favouriteMovies().size() > maxMovies) {
        throw new ValidationException("No se pueden agregar mas de " + maxMovies + " películas a una persona."); 
      }
      List<Movie> entityList = MovieMapper.toEntityList(data.favouriteMovies());
      person.setFavouriteMovies(entityList);
    }

    this.repository.save(person);

    return new PersonSimpleResponseDTO(person);
  }

  public PersonSimpleResponseDTO updatePerson(Long id, UpdatePersonDTO person){
    Optional<Person> foundPersonById = this.repository.findById(id);
    if (foundPersonById.isEmpty()){
      throw new PersonNotFoundException("Person con el id: " + id + "No encontrada");
    }

    Person existing = foundPersonById.get();
    existing.merge(person);
    this.repository.save(existing);

    return new PersonSimpleResponseDTO(existing);
  }

  public String deletePerson(Long id){
    this.repository.delete(id);
    return "Se ha eliminado correctamente";
  }
}
