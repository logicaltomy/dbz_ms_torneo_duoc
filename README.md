# Microservicio B: Tournament Service

Proyecto base para enseñar comunicacion entre microservicios con Spring Boot y OpenFeign.

En esta etapa trabajamos con el microservicio local de torneo, que consume el microservicio de personajes para recuperar la ficha del luchador antes de inscribirlo.

## Objetivo de la clase

Mostrar el flujo completo de datos entre servicios:

`Postman -> Controller -> Service -> Feign Client -> Microservicio de Personajes`

Este proyecto representa el Microservicio B del ecosistema DBZ:

- recibe el nombre de un luchador
- consulta su ficha en el microservicio de personajes
- construye la respuesta de inscripcion al torneo

## Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Validation
- Spring Cloud OpenFeign
- Lombok

## Estructura didactica

- `controller`: recibe la peticion HTTP del torneo.
- `service`: coordina la inscripcion y arma la respuesta final.
- `client`: define la llamada Feign al microservicio remoto.
- `dto`: separa lo que entra al endpoint y lo que vuelve como respuesta.
- `exception`: centraliza errores de validacion y fallas del servicio remoto.

## Configuracion local esperada

El proyecto viene configurado en `src/main/resources/application.properties`.

Valores actuales:

- Puerto del microservicio torneo: `8081`
- URL del microservicio de personajes: `http://localhost:8080`

Para que este servicio funcione correctamente, primero debes levantar `dbz_ms_duoc`, porque desde ahi se obtiene la informacion del luchador.

## Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

Si usas Windows:

```bash
mvnw.cmd spring-boot:run
```

## Orden recomendado de arranque

1. Levantar `dbz_ms_duoc` en el puerto `8080`.
2. Levantar `ms_torneo` en el puerto `8081`.
3. Probar el endpoint desde Postman.

## Endpoint disponible

### 1. Inscribir luchador en el torneo

`POST /api/tournament/register`

Ejemplo de body:

```json
{
  "characterName": "Goku"
}
```

Respuesta esperada:

```json
{
  "tournamentName": "Torneo de las Artes Marciales",
  "status": "INSCRITO",
  "characterId": 1,
  "characterName": "Goku",
  "planet": "Vegeta",
  "descripcion": "sayayin Goku - Planeta Vegeta",
  "message": "El luchador fue inscrito correctamente usando la ficha recuperada por Feign"
}
```

## Validaciones y errores

- Si `characterName` viene vacio, la API responde `400 Bad Request`.
- Si el microservicio de personajes no esta disponible o falla la consulta, la API responde `502 Bad Gateway`.
- Si el personaje no existe en el microservicio remoto, la llamada tambien termina en error desde la integracion Feign.

## Enfoque de la clase

Este microservicio no guarda datos en base de datos. Su objetivo es mostrar:

- como declarar un cliente Feign
- como consumir otro microservicio por nombre de personaje
- como transformar la respuesta remota en una respuesta propia del torneo
- como manejar errores cuando la dependencia externa falla
