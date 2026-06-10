package com.prueba_tecnica_uteam.burgos_santiago.dto.request;

import jakarta.validation.constraints.NotBlank;

public record MovieDTO(
  @NotBlank
  String title,

  @NotBlank
  String category
){}
