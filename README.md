# CRUD Kotlin Spring Boot con Feign Client

## Descripción

Este proyecto es un ejemplo de un CRUD (Create, Read, Update, Delete) implementado en **Kotlin** usando **Spring Boot**. Incluye dos formas de acceder a los datos de `User`:

1. **REST Controller tradicional** (`UserController`) que interactúa con `UserService`.
2. **Feign Client** (`FeignUserController` y `FeignUserService`) para consumir los endpoints REST de forma declarativa.

## Estructura del proyecto

```
crud-kotlin-spring-boot/
│
├─ build.gradle.kts
├─ settings.gradle.kts
├─ src/
│   └─ main/
│       └─ kotlin/
│           └─ com/example/crudkotlinspringboot/
│               ├─ client/       <-- Interfaces Feign
│               ├─ controller/   <-- Controladores REST y Feign
│               ├─ model/        <-- Clases de dominio (User)
│               └─ service/      <-- Servicios (UserService, FeignUserService)
└─ README.md  <-- Documentación del proyecto
```

## Endpoints disponibles

### REST UserController

* `GET /users` - Obtiene todos los usuarios.
* `GET /users/{id}` - Obtiene un usuario por ID.
* `POST /users` - Crea un usuario (cuerpo JSON con `name` y `email`).

### Feign FeignUserController

* `GET /feign/users` - Obtiene todos los usuarios usando Feign.
* `GET /feign/users/{id}` - Obtiene un usuario por ID usando Feign.
* `POST /feign/users` - Crea un usuario usando Feign.

## Ejemplo de JSON para crear usuario

```json
{
  "name": "Juan Perez",
  "email": "juan.perez@example.com"
}
```

## Configuración

1. Asegúrate de tener **JDK 17** o superior.
2. Configura el puerto en `application.properties` si deseas cambiarlo (por defecto `8080`).
3. Ejecuta la aplicación desde IntelliJ o con `./gradlew bootRun`.

## Notas sobre Feign

El `@FeignClient` está configurado así:

```kotlin
@FeignClient(name = "user-client", url = "http://localhost:8080")
interface UserClient { ... }
```

Esto indica que Feign consumirá los endpoints REST del mismo servicio en `localhost:8080`.

* `/users` se corresponde con `UserController`.
* `/feign/users` se corresponde con `FeignUserController` y utiliza el FeignClient para consumir los mismos endpoints.

## Ejecución

1. Levanta la aplicación.
2. Accede a:

    * `http://localhost:8080/` para verificar que la app está corriendo.
    * `http://localhost:8080/users` para usar el CRUD tradicional.
    * `http://localhost:8080/feign/users` para consumirlo vía Feign.

## Dependencias principales

* Spring Boot Web
* Spring Boot Data JPA
* OpenFeign
* Jackson Kotlin Module

---

Creado como ejemplo educativo para integrar **Spring Boot**, **Kotlin**, **REST Controllers** y **Feign Client**.
