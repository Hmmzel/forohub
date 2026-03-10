# ForoHub - API REST con Spring Boot

API REST para un foro (tópicos) con autenticación JWT, CRUD de tópicos, paginación y validaciones.

## Estructura del proyecto

```
com.forohub
│
├── config
│   ├── DataLoader.java          # Crea usuario inicial si no hay usuarios
│   ├── ExceptionHandlerConfig   # Manejo de errores (ej. 401 en login)
│   └── SecurityConfig.java      # Configuración Spring Security + JWT
│
├── controller
│   ├── AuthController.java      # POST /login
│   └── TopicoController.java    # CRUD tópicos
│
├── dto
│   ├── DatosActualizarTopico.java
│   ├── DatosDetalleTopico.java
│   ├── DatosJWT.java
│   ├── DatosListadoTopico.java
│   ├── DatosLogin.java
│   └── DatosRegistroTopico.java
│
├── model
│   ├── Topico.java
│   └── Usuario.java
│
├── repository
│   ├── TopicoRepository.java
│   └── UsuarioRepository.java
│
├── security
│   ├── SecurityFilter.java      # Filtro JWT en cada request
│   └── TokenService.java        # Generación y validación de tokens
│
├── service
│   └── AuthService.java         # Lógica de autenticación
│
└── ForohubApplication.java
```

## Recursos

- **Migraciones Flyway:** `src/main/resources/db/migration/`
  - `V1__create_table_topicos.sql`
  - `V2__create_table_usuarios.sql`
- **Configuración:** `src/main/resources/application.properties`
- **Ejemplos Postman:** ver `POSTMAN_EJEMPLOS.md`
- **Cómo ejecutar:** ver `INSTRUCCIONES_EJECUCION.md`

## Endpoints

| Método | Ruta              | Auth | Descripción              |
|--------|-------------------|------|--------------------------|
| POST   | /login            | No   | Login, devuelve JWT      |
| GET    | /topicos          | No   | Listar tópicos (paginado)|
| GET    | /topicos/{id}     | No   | Detalle de un tópico     |
| POST   | /topicos          | Sí   | Crear tópico             |
| PUT    | /topicos/{id}     | Sí   | Actualizar tópico        |
| DELETE | /topicos/{id}     | Sí   | Eliminar tópico          |

## Dependencias Maven principales

- Spring Web
- Spring Data JPA
- Spring Security
- Spring Validation
- Flyway
- MySQL Driver
- JJWT (JWT)
- Lombok

Ver `pom.xml` para versiones completas.
