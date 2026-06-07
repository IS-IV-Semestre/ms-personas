# Documentación Técnica — ms-persona

## 1. Visión General

`ms-persona` es un microservicio REST desarrollado con Spring Boot para gestionar y consultar personas. Su objetivo principal es exponer un endpoint que devuelve las personas mayores de edad, aplicando la regla de negocio `edad >= 18`.

El proyecto está organizado con una aproximación de arquitectura hexagonal (Ports & Adapters), separando claramente el dominio de la infraestructura.

---

## 2. Tecnologías Principales

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Web Services
- Spring Data JPA
- MySQL Connector/J 9.6.0
- Lombok
- Maven con wrapper (`mvnw`, `mvnw.cmd`)

---

## 3. Estructura del Proyecto

```
ms-persona/
├── pom.xml
├── README.md
├── DOCUMENTACION_TECNICA.md
├── src/
│   ├── main/
│   │   ├── java/com/empresa/
│   │   │   ├── MsPersonaApplication.java
│   │   │   ├── application/
│   │   │   │   ├── port/in/PersonaPortIn.java
│   │   │   │   ├── port/out/PersonaPortOut.java
│   │   │   │   └── usecase/persona/PersonaUseCase.java
│   │   │   ├── domain/
│   │   │   │   ├── modelo/dto/Persona.java
│   │   │   │   └── service/
│   │   │   │       ├── PersonaService.java
│   │   │   │       └── PersonaServiceImpl.java
│   │   │   └── insfracture/
│   │   │       ├── adapter/persona/
│   │   │       │   ├── PersonaDataAdapter.java
│   │   │       │   └── ConsultaMysqlJpaAdapter.java
│   │   │       ├── config/
│   │   │       │   ├── bean/BeanConfig.java
│   │   │       │   └── parametros/Parametros.java
│   │   │       ├── persistence/
│   │   │       │   ├── entity/PersonaEntity.java
│   │   │       │   └── repository/PersonaRepository.java
│   │   │       └── web/
│   │   │           ├── controller/PersonaController.java
│   │   │           ├── controller/PersonaViewController.java
│   │   │           └── response/ApiResponse.java
│   │   └── resources/application.properties
│   └── test/java/com/empresa/MsPersonaApplicationTests.java
```

---

## 4. Arquitectura y Flujo de Datos

### 4.1. Capas

- **Capa de Entrada / Adaptadores de Entrada**
  - `PersonaController`
  - `PersonaViewController`
- **Capa de Aplicación / Puertos**
  - `PersonaPortIn`
  - `PersonaUseCase`
- **Capa de Dominio / Servicio**
  - `PersonaService`
  - `PersonaServiceImpl`
- **Capa de Salida / Adaptadores de Infraestructura**
  - `PersonaPortOut`
  - `PersonaDataAdapter` (mock)
  - `ConsultaMysqlJpaAdapter` (MySQL, actualmente no activado como puerto de salida)
- **Persistencia**
  - `PersonaEntity`
  - `PersonaRepository`

### 4.2. Flujo de ejecución

1. El usuario hace una petición `GET` a `/api/persona/getmayoresedad` o `/api/persona/view/getmayoresedad`.
2. El `PersonaController` o `PersonaViewController` invoca `PersonaPortIn.viewPersonaMayoresEdad()`.
3. `PersonaUseCase` delega en `PersonaService.getPersonaMayoresEdad()`.
4. `PersonaServiceImpl` obtiene la lista completa de personas desde `PersonaPortOut.getPersona()`.
5. Se filtran las personas con `edad >= 18`.
6. Se devuelve la respuesta encapsulada en `ApiResponse`.

### 4.3. Diagrama simplificado

```
[HTTP REQUEST] --> Controller --> UseCase (PortIn) --> Service --> PortOut --> Adapter --> Data
```

---

## 5. Detalles Clave de Implementación

### 5.1. Valores de configuración

- Puerto del servidor: `8082`
- Base de datos MySQL: `jdbc:mysql://localhost:3307/personas_db`
- Usuario: `root`
- Contraseña: `123456`

### 5.2. Endpoints existentes

| URL | Método | Descripción |
|---|---|---|
| `/api/persona/getmayoresedad` | `GET` | Retorna personas mayores de edad. |
| `/api/persona/view/getmayoresedad` | `GET` | Retorna personas mayores de edad (ruta alternativa). |

### 5.3. Swagger / OpenAPI

La documentación interactiva de la API está disponible mediante **springdoc-openapi** una vez que el servicio esté en ejecución:

| Recurso | URL |
|---|---|
| Swagger UI | `http://localhost:8082/swagger-ui/index.html` |
| OpenAPI JSON | `http://localhost:8082/v3/api-docs` |
| OpenAPI YAML | `http://localhost:8082/v3/api-docs.yaml` |

> Dependencia agregada en `pom.xml`: `springdoc-openapi-starter-webmvc-ui:2.8.9`

### 5.3. Respuesta estándar

La API utiliza la clase `ApiResponse<T>` para estandarizar todas las respuestas con los siguientes campos:

- `success` (boolean)
- `message` (String)
- `data` (T)
- `errors` (Object)
- `timestamp` (LocalDateTime)

### 5.4. Lógica de negocios

- `PersonaServiceImpl.getPersonaMayoresEdad()` filtra la lista de personas usando `p.getEdad() >= 18`.
- La fuente de datos actual proviene de `PersonaDataAdapter`, que devuelve una lista en memoria con registros de prueba.

### 5.5. Adaptador MySQL

`ConsultaMysqlJpaAdapter` está diseñado para mapear entidades JPA a DTO:

- Consulta `PersonaRepository.findAll()`
- Convierte `PersonaEntity` a `Persona`

Actualmente no implementa la interfaz `PersonaPortOut` activamente, por lo que no forma parte del flujo principal. Para activarlo se debería:

1. Implementar `PersonaPortOut` en `ConsultaMysqlJpaAdapter`.
2. Asegurar que Spring seleccione ese bean en vez de `PersonaDataAdapter`.

---

## 6. Configuración de Beans

`BeanConfig` define los beans principales que ensamblan la aplicación manualmente:

- `personaService(PersonaPortOut personaPortOut)` → instancia `PersonaServiceImpl`
- `personaPortIn(PersonaService personaService)` → instancia `PersonaUseCase`

Este enfoque hace explícita la inyección de dependencias sin usar anotaciones `@Service` en la capa de servicio y `@Component` en la capa de dominio.

---

## 7. Entidades y Modelos

### 7.1. `PersonaEntity`

- `@Entity`
- `@Table(name = "persona")`
- Campos:
  - `id` (Long, `@Id`, `@GeneratedValue`)
  - `nombre` (String)
  - `apellido` (String)
  - `edad` (int)

### 7.2. `Persona` (DTO)

- `id` (Long)
- `nombre` (String)
- `apellido` (String)
- `edad` (int)

Esta clase usa Lombok para generar getters, setters, constructores sin código repetitivo.

---

## 8. Dependencias Maven relevantes

- `spring-boot-starter-webmvc`
- `spring-boot-starter-webservices`
- `spring-boot-starter-data-jpa`
- `mysql-connector-j`
- `springdoc-openapi-starter-webmvc-ui` (Swagger UI + OpenAPI 3)
- `spring-boot-devtools` (runtime, opcional)
- `lombok`
- Dependencias de prueba de Spring Boot

---

## 9. Ejecución

### 9.1. Con Maven Wrapper

```bash
./mvnw spring-boot:run
```

### 9.2. Crear JAR

```bash
./mvnw clean package
```

### 9.3. Ejecutar JAR

```bash
java -jar target/ms-persona-1.0.jar
```

---

## 10. Pruebas

El proyecto incluye una prueba básica en `MsPersonaApplicationTests` que verifica que el contexto de Spring Boot se carga correctamente.

Para ejecutar las pruebas:

```bash
./mvnw test
```

---

## 11. Observaciones y recomendaciones

- El endpoint principal está activo y permite validar la regla de negocio de mayores de edad.
- El adaptador de datos actual es una implementación en memoria para pruebas y demos.
- Para completar la integración con MySQL, se debe habilitar el adaptador `ConsultaMysqlJpaAdapter` y garantizar la existencia de la tabla `persona`.
- El proyecto usa `8082` como puerto de aplicación y MySQL en `3307`; ajustar según el entorno.
- `PersonaPortIn` y `PersonaPortOut` representan los puertos de entrada y salida de la arquitectura hexagonal.

---

## 12. Referencias de archivos clave

- `pom.xml` — dependencias y plugins de compilación.
- `MsPersonaApplication.java` — clase de arranque Spring Boot.
- `BeanConfig.java` — configuración de beans para la inyección de dependencias.
- `PersonaController.java` / `PersonaViewController.java` — endpoints REST.
- `PersonaUseCase.java` — caso de uso de consulta de personas mayores.
- `PersonaServiceImpl.java` — regla de negocio de filtrado de edad.
- `PersonaDataAdapter.java` — adaptador de datos en memoria.
- `ConsultaMysqlJpaAdapter.java` — adaptador de persistencia MySQL.
- `PersonaRepository.java` — repositorio JPA.
- `application.properties` — configuración de servidor y base de datos.
