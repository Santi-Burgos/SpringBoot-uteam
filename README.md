# API REST - Personas y Películas

API REST desarrollada con Spring Boot y Java.

Los datos se almacenan en memoria utilizando un HashMap.

## Requisitos

* Java 21
* Maven

## Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La API quedará disponible en:

```text
http://localhost:8080
```

## Endpoints

### Personas

| Método | Endpoint                    | Descripción                |
| ------ | --------------------------- | -------------------------- |
| GET    | `/persons`                  | Listar personas            |
| GET    | `/persons/{id}`             | Obtener persona por ID     |
| GET    | `/persons/search?name=juan` | Buscar personas por nombre |
| POST   | `/persons`                  | Crear persona              |
| PATCH  | `/persons/{id}`             | Actualizar una persona     |
| DELETE | `/persons/{id}`             | Eliminar una persona       |

### Películas

| Método | Endpoint                                  |
| ------ | ----------------------------------------- |
| GET    | `/persons/{personId}/movies`              |
| POST   | `/persons/{personId}/movies`              |
| DELETE | `/persons/{personId}/movies/{movieTitle}` |

## Ejemplo de creación de persona

```json
{
  "firstName": "Santiago",
  "lastName": "Burgos",
  "birthday": "1990-11-05",
  "hasInsurance": true,
  "favouriteMovies": [
    {
      "title": "Interstellar",
      "category": "Sci-Fi"
    }
  ]
}
```

## Notas

* La aplicación carga algunos datos de ejemplo al iniciar.
* Las actualizaciones son parciales: solo se modifican los campos enviados.
* El límite de películas por persona es configurable mediante la propiedad `person.movies.max-limit`.
* Los datos se pierden al reiniciar la aplicación porque se almacenan únicamente en memoria.
