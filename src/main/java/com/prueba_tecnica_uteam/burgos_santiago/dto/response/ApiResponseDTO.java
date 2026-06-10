package com.prueba_tecnica_uteam.burgos_santiago.dto.response;

public record ApiResponseDTO<T>(
  boolean success,
  T data,
  String message
){}
