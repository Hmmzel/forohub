# Instrucciones para ejecutar el proyecto ForoHub

## Requisitos previos

- **Java 17** o superior
- **Maven 3.6+**
- **MySQL** (por ejemplo 8.x) en ejecución

## Base de datos MySQL

1. Crea la base de datos:
   ```sql
   CREATE DATABASE forohub;
   ```

2. Configuración en `src/main/resources/application.properties`:
   - `spring.datasource.url=jdbc:mysql://localhost:3306/forohub`
   - `spring.datasource.username=root`
   - `spring.datasource.password=admin`

   Ajusta `username` y `password` según tu instalación de MySQL.

## Ejecutar la aplicación

Desde la raíz del proyecto:

```bash
mvn spring-boot:run
```

O compilar y ejecutar el JAR:

```bash
mvn clean package
java -jar target/forohub-0.0.1-SNAPSHOT.jar
```

La aplicación quedará disponible en **http://localhost:8080**.

## Migraciones Flyway

Al arrancar, Flyway aplicará automáticamente:

- **V1__create_table_topicos.sql** – tabla `topicos`
- **V2__create_table_usuarios.sql** – tabla `usuarios`

No es necesario ejecutar los scripts a mano. Con `spring.jpa.hibernate.ddl-auto=validate` el esquema lo gestiona Flyway.

## Usuario inicial

Si no existe ningún usuario en la tabla `usuarios`, se crea uno de prueba:

- **Login:** `admin`
- **Password:** `123456`

Úsalo para **POST /login** y obtener el token JWT para los endpoints protegidos.

## Probar con Postman

Ver archivo **POSTMAN_EJEMPLOS.md** para ejemplos de cada endpoint (login, listar, detalle, crear, actualizar y eliminar tópicos).

Resumen rápido:

1. **POST** `/login` con `{"login":"admin","password":"123456"}` → obtienes `token`.
2. En requests a **POST /topicos**, **PUT /topicos/{id}** y **DELETE /topicos/{id}**, añade el header:  
   `Authorization: Bearer <token>`.
