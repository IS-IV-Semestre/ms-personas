# ms-persona

Microservicio REST para la gestión y consulta de personas, desarrollado con Spring Boot siguiendo arquitectura hexagonal (Puertos y Adaptadores).

## Tabla de Contenidos

- [Descripción](#descripción)
- [Tecnologías](#tecnologías)
- [Arquitectura](#arquitectura)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Endpoints](#endpoints)
- [Configuración](#configuración)
- [Base de Datos](#base-de-datos)
- [Configuración en Spring Tool Suite](#configuración-en-spring-tool-suite)
- [Ejecución](#ejecución)
- [Pruebas](#pruebas)

---

## Descripción

`ms-persona` es un microservicio que expone una API REST para consultar personas mayores de edad (18 años o más). Implementa el patrón de arquitectura hexagonal separando claramente el dominio de la infraestructura mediante puertos y adaptadores.

---

## Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.6 |
| Spring Web MVC | 4.0.6 |
| Spring Data JPA | 4.0.6 |
| MySQL Connector/J | 9.6.0 |
| Lombok | (gestionado por Spring Boot) |
| Maven | Wrapper incluido |

---

## Arquitectura

El proyecto implementa **arquitectura hexagonal** (Ports & Adapters) con las siguientes capas:

```
┌─────────────────────────────────────────────────────────┐
│                     INFRASTRUCTURE                       │
│                                                          │
│   ┌──────────────┐         ┌───────────────────────┐   │
│   │  Controllers  │         │  Adapters / Repository │   │
│   │ (REST API)   │         │  (MySQL / Mock Data)   │   │
│   └──────┬───────┘         └──────────┬────────────┘   │
│          │                            │                  │
└──────────┼────────────────────────────┼──────────────────┘
           │                            │
┌──────────▼────────────────────────────▼──────────────────┐
│                       DOMAIN                              │
│                                                           │
│   PortIn ◄──── UseCase ◄──── Service ────► PortOut       │
│   (input)     (app layer)   (domain logic) (output)      │
└───────────────────────────────────────────────────────────┘
```

### Capas

- **`application/`** — Casos de uso que orquestan la lógica de negocio (`PersonaUseCase`).
- **`domain/`** — Modelos, interfaces de servicio y puertos (`PersonaPortIn`, `PersonaPortOut`).
- **`insfracture/`** — Adaptadores REST, adaptadores de persistencia, entidades JPA, repositorios y configuración de beans.

---

## Estructura del Proyecto

```
ms-persona/
├── src/
│   ├── main/
│   │   ├── java/com/empresa/
│   │   │   ├── MsPersonaApplication.java
│   │   │   ├── application/
│   │   │   │   └── usecase/persona/
│   │   │   │       └── PersonaUseCase.java
│   │   │   ├── domain/
│   │   │   │   ├── modelo/dto/
│   │   │   │   │   └── Persona.java
│   │   │   │   ├── port/
│   │   │   │   │   ├── in/PersonaPortIn.java
│   │   │   │   │   └── out/PersonaPortOut.java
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
│   │   │           ├── controller/
│   │   │           │   ├── PersonaController.java
│   │   │           │   └── PersonaViewController.java
│   │   │           └── response/ApiResponse.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/empresa/
│           └── MsPersonaApplicationTests.java
├── pom.xml
├── mvnw
└── mvnw.cmd
```

---

## Endpoints

### Base URL: `http://localhost:8082`

| Método | Ruta | Descripción |
|---|---|---|
| `GET` | `/api/persona/getmayoresedad` | Retorna personas mayores de edad |
| `GET` | `/api/persona/view/getmayoresedad` | Retorna personas mayores de edad (vista alternativa) |

### Ejemplo de respuesta

```json
{
  "success": true,
  "mensaje": "OK",
  "datos": [
    {
      "id": 1,
      "nombre": "Juan",
      "apellido": "García",
      "edad": 25
    }
  ],
  "errores": null,
  "timestamp": "2026-05-06T10:30:00"
}
```

> **Nota:** CORS habilitado con `@CrossOrigin("*")` en todos los controladores.

---

## Configuración

El archivo `src/main/resources/application.properties` contiene la configuración principal:

```properties
spring.application.name=ms-persona
server.port=8082

# MySQL
spring.datasource.url=jdbc:mysql://localhost:3307/personas_db
spring.datasource.username=root
spring.datasource.password=123456
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

> **Importante:** Ajusta las credenciales de base de datos según tu entorno antes de ejecutar.

---

## Base de Datos

El microservicio se conecta a **MySQL** en el puerto `3307`. Crea la base de datos y la tabla antes de iniciar la aplicación:

```sql
CREATE DATABASE IF NOT EXISTS personas_db;

USE personas_db;

CREATE TABLE IF NOT EXISTS persona (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre  VARCHAR(255),
    apellido VARCHAR(255),
    edad    INT
);
```

> **Nota:** El adaptador activo actualmente es `PersonaDataAdapter` (datos en memoria/mock). El adaptador `ConsultaMysqlJpaAdapter` está disponible para integrar la base de datos MySQL cuando sea requerido.

---

## Configuración en Spring Tool Suite

Versión utilizada: **Spring Tools 4 for Eclipse 5.1.1.RELEASE**

### 1. Importar el proyecto

1. Abre STS y selecciona el workspace `workspace-spring-tools-for-eclipse-5.1.1.RELEASE`.
2. Ve a **File → Import → Maven → Existing Maven Projects**.
3. En **Root Directory**, selecciona la carpeta `ms-persona`.
4. Verifica que `pom.xml` aparece en la lista y haz clic en **Finish**.
5. STS descargará las dependencias automáticamente.

### 2. Configurar el JDK 21

Verifica que STS usa Java 21:

1. Ve a **Window → Preferences → Java → Installed JREs**.
2. Haz clic en **Add → Standard VM** y selecciona la carpeta de tu JDK 21.
3. Marca el JDK 21 como predeterminado y haz clic en **Apply and Close**.

Configura el compilador del proyecto:

1. Clic derecho sobre el proyecto → **Properties → Java Compiler**.
2. Asegúrate de que **Compiler compliance level** sea `21`.
3. Haz clic en **Apply and Close**.

### 3. Instalar y configurar Lombok

Lombok genera automáticamente getters, setters y constructores. Debe estar integrado con STS:

1. Localiza el archivo `lombok.jar` en tu repositorio Maven local:
   ```
   ~/.m2/repository/org/projectlombok/lombok/<version>/lombok-<version>.jar
   ```
2. Ejecuta el JAR como instalador:
   ```bash
   java -jar lombok-<version>.jar
   ```
3. El instalador detecta Eclipse/STS automáticamente. Selecciona tu instalación de STS y haz clic en **Install / Update**.
4. Reinicia STS.

Verifica que el procesamiento de anotaciones está habilitado en el proyecto:

1. Clic derecho sobre el proyecto → **Properties → Java Compiler → Annotation Processing**.
2. Activa **Enable annotation processing**.
3. En **Factory Path**, verifica que el JAR de Lombok aparece listado.

### 4. Actualizar las dependencias Maven

Si el proyecto muestra errores tras importar:

1. Clic derecho sobre el proyecto → **Maven → Update Project**.
2. Marca **Force Update of Snapshots/Releases**.
3. Haz clic en **OK**.

### 5. Ejecutar la aplicación desde STS

**Opción A — Spring Boot Dashboard (recomendado):**

1. Abre la vista **Spring Boot Dashboard** (`Window → Show View → Other → Spring → Spring Boot Dashboard`).
2. El proyecto `ms-persona` aparece en la lista.
3. Haz clic en el botón ▶ (Start) para iniciar.

**Opción B — Run As:**

1. Clic derecho sobre `MsPersonaApplication.java` → **Run As → Spring Boot App**.

**Opción C — Maven:**

1. Clic derecho sobre el proyecto → **Run As → Maven build...**.
2. En **Goals**, escribe `spring-boot:run` y haz clic en **Run**.

### 6. Verificar el arranque

En la consola de STS deberías ver:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
...
Started MsPersonaApplication in X.XXX seconds
```

La aplicación estará disponible en `http://localhost:8082`.

### 7. Solución de problemas comunes

| Problema | Solución |
|---|---|
| Errores de anotaciones `@Data`, `@Getter` | Reinstala Lombok y reinicia STS |
| `ClassNotFoundException` al arrancar | Ejecuta **Maven → Update Project** |
| Puerto 8082 ocupado | Cambia `server.port` en `application.properties` |
| Errores de compilación con Java 21 | Verifica **Java Compiler compliance level = 21** |
| `Cannot connect to MySQL` | Asegúrate de que MySQL corra en el puerto `3307` |

---

## Ejecución

### Requisitos previos

- Java 21+
- MySQL 8+ corriendo en el puerto `3307`
- Maven (o usar el wrapper incluido)

### Con Maven Wrapper

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

### Generar JAR ejecutable

```bash
mvnw.cmd clean package
java -jar target/ms-persona-1.0.jar
```

La aplicación quedará disponible en: `http://localhost:8082`

---

## Pruebas

```bash
mvnw.cmd test
```

Actualmente el proyecto cuenta con una prueba básica de carga del contexto de Spring (`contextLoads`).

---

## Información del Proyecto

| Campo | Valor |
|---|---|
| Group ID | `com.empresa` |
| Artifact ID | `ms-persona` |
| Versión | `1.0` |
| Puerto | `8082` |
