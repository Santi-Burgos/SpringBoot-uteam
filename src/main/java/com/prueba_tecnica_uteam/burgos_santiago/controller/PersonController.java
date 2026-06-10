package com.prueba_tecnica_uteam.burgos_santiago.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prueba_tecnica_uteam.burgos_santiago.dto.request.CreatePersonDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.request.UpdatePersonDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.ApiResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.PersonFullResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.dto.response.PersonSimpleResponseDTO;
import com.prueba_tecnica_uteam.burgos_santiago.service.PersonService;

import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/persons")
public class PersonController{
  private final PersonService personService;
  
  public PersonController(PersonService service){
    this.personService = service;
  }

  @GetMapping
  public ApiResponseDTO<List<PersonSimpleResponseDTO>> getAllPersons(){
    List<PersonSimpleResponseDTO> allPersons = this.personService.getAllPersons();
    return new ApiResponseDTO<>(true, allPersons, "Personas obtenidas con exito");
  }

  @GetMapping("/{id}")
  public ApiResponseDTO<PersonFullResponseDTO> findOnePerson(
    @PathVariable Long id
  ){
    PersonFullResponseDTO getPerson =  this.personService.findPersonById(id);
    return new ApiResponseDTO<>(true, getPerson, "Persona obtenida con exito");
  }

  @GetMapping("/search")
  public ApiResponseDTO<List<PersonSimpleResponseDTO>> findPersonsByName(
    @RequestParam String name
  ){
    List<PersonSimpleResponseDTO> findAllByName = this.personService.findPersonByName(name);
    return new ApiResponseDTO<>(true, findAllByName, "Personas obtenidas con exito");
  }

  @PostMapping
  public ResponseEntity<ApiResponseDTO<PersonSimpleResponseDTO>> createPerson(@RequestBody CreatePersonDTO data){
    PersonSimpleResponseDTO created = this.personService.createPerson(data);
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(new ApiResponseDTO<>(true, created, "Persona creada con exito"));
  }

  @PatchMapping("/update/{id}")
  public ApiResponseDTO<PersonSimpleResponseDTO> updatePerson(
    @PathVariable Long id,
    @RequestBody UpdatePersonDTO person
  ){
    PersonSimpleResponseDTO updatedPerson = this.personService.updatePerson(id, person);
    return new ApiResponseDTO<>(true, updatedPerson, "Persona modificada con exito");
  }

  @DeleteMapping("/{id}")
  public ApiResponseDTO<String> deletePerson(
    @PathVariable Long id
  ){
    String deletedPerson = this.personService.deletePerson(id);
    return new ApiResponseDTO<>(true, null, deletedPerson);
  }
}