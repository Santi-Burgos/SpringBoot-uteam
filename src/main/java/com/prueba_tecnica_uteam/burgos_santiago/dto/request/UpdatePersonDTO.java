package com.prueba_tecnica_uteam.burgos_santiago.dto.request;

import java.util.List;

public record UpdatePersonDTO(

    Long id,
    String firstName,
    String lastName,
    String birthday,
    Boolean hasInsurance,
    List<MovieDTO> favouriteMovies

) {
}
