package com.prueba_tecnica_uteam.burgos_santiago.repository;

import com.prueba_tecnica_uteam.burgos_santiago.model.Person;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class PersonRepository {
  private final Map<Long, Person> persons = new HashMap<>();
  private Long currentId = 1L;

  public List<Person> findAll(){
    return new ArrayList<>(persons.values());
  }

  public Optional<Person> findById(Long id){
    return Optional.ofNullable(persons.get(id));
  }

  public List<Person> findByName(String name) {
    String lowerName = name.toLowerCase();
    
    return persons.values().stream()
      .filter(p -> p.getFirstName() != null && p.getFirstName().toLowerCase().contains(lowerName))
      .toList();
  }

  public Person save(Person person){
    if(person.getId() == null){
      person.setId(currentId++);
    }
    persons.put(person.getId(), person);
    return person;
  }
  
  public void delete(Long id){
    persons.remove(id);
  }
}
