# Ejemplos de requests para Postman - ForoHub

Base URL: `http://localhost:8080`

---

## 1. Login (obtener token JWT)

**POST** `/login`

**Headers:**
- `Content-Type: application/json`

**Body (raw JSON):**
```json
{
  "login": "admin",
  "password": "123456"
}
```

**Respuesta esperada (200):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

Guarda el valor de `token` para usarlo en los siguientes requests protegidos.

---

## 2. Listar tópicos (paginado) – Público

**GET** `/topicos?page=0&size=10&sort=fechaCreacion,desc`

No requiere Authorization.

**Respuesta esperada (200):**
```json
{
  "content": [
    {
      "id": 1,
      "titulo": "Duda sobre Spring",
      "mensaje": "¿Cómo configuro JWT?",
      "autor": "admin",
      "curso": "Spring Boot",
      "fechaCreacion": "2025-03-10T12:00:00",
      "status": "ABIERTO"
    }
  ],
  "pageable": { ... },
  "totalPages": 1,
  "totalElements": 1,
  "size": 10,
  "number": 0,
  "first": true,
  "last": true,
  "numberOfElements": 1,
  "empty": false
}
```

---

## 3. Ver detalle de un tópico – Público

**GET** `/topicos/1`

No requiere Authorization.

**Respuesta esperada (200):**
```json
{
  "id": 1,
  "titulo": "Duda sobre Spring",
  "mensaje": "¿Cómo configuro JWT?",
  "autor": "admin",
  "curso": "Spring Boot",
  "fechaCreacion": "2025-03-10T12:00:00",
  "status": "ABIERTO"
}
```

**Si no existe (404):** cuerpo con mensaje de error.

---

## 4. Crear tópico – Requiere autenticación

**POST** `/topicos`

**Headers:**
- `Content-Type: application/json`
- `Authorization: Bearer <token>` (el token obtenido en login)

**Body (raw JSON):**
```json
{
  "titulo": "Duda sobre Spring Boot",
  "mensaje": "¿Cómo configuro la seguridad JWT?",
  "autor": "admin",
  "curso": "Spring Boot"
}
```

**Respuesta esperada (201):**
```json
{
  "id": 1,
  "titulo": "Duda sobre Spring Boot",
  "mensaje": "¿Cómo configuro la seguridad JWT?",
  "autor": "admin",
  "curso": "Spring Boot",
  "fechaCreacion": "2025-03-10T12:00:00",
  "status": "ABIERTO"
}
```

**Si título+mensaje duplicados (409):** conflicto, ya existe un tópico con ese título y mensaje.

**Si falta token o es inválido (401):** no autorizado.

---

## 5. Actualizar tópico – Requiere autenticación

**PUT** `/topicos/1`

**Headers:**
- `Content-Type: application/json`
- `Authorization: Bearer <token>`

**Body (raw JSON):**
```json
{
  "titulo": "Duda actualizada sobre Spring Boot",
  "mensaje": "¿Cómo configuro la seguridad JWT paso a paso?",
  "autor": "admin",
  "curso": "Spring Boot"
}
```

**Respuesta esperada (200):** mismo formato que detalle (objeto del tópico actualizado).

**Si otro tópico tiene mismo título y mensaje (409):** conflicto.

**Si no existe el id (404):** no encontrado.

---

## 6. Eliminar tópico – Requiere autenticación

**DELETE** `/topicos/1`

**Headers:**
- `Authorization: Bearer <token>`

**Respuesta esperada (204):** sin cuerpo.

**Si no existe el id (404):** no encontrado.

---

## Usuario de prueba

Tras ejecutar la aplicación, se crea automáticamente un usuario de prueba si la tabla está vacía:

- **Login:** `admin`
- **Password:** `123456`

Usa estas credenciales en **POST /login** para obtener el token y probar POST, PUT y DELETE de tópicos.

---

# Pruebas prácticas (checklist en Postman)

Copia cada request tal cual para verificar que el proyecto se comporta bien. Base URL: `http://localhost:8080`.

---

## A. Login

| # | Método | URL | Body | Esperado |
|---|--------|-----|------|----------|
| A1 | POST | `http://localhost:8080/login` | `{"login":"admin","password":"123456"}` | **200** + `token` en el JSON |
| A2 | POST | `http://localhost:8080/login` | `{"login":"admin","password":"mal"}` | **401** + `{"error":"Credenciales inválidas"}` |
| A3 | POST | `http://localhost:8080/login` | `{"login":"","password":"123456"}` | **400** (validación) |

**Headers en A1–A3:** `Content-Type: application/json`

---

## B. Validaciones de tópicos (400)

En todos: **POST** `http://localhost:8080/topicos`  
**Headers:** `Content-Type: application/json` y `Authorization: Bearer <TU_TOKEN>` (obtén el token con A1).

| # | Body | Esperado |
|---|------|----------|
| B1 | `{"titulo":"","mensaje":"Texto","autor":"admin","curso":"Spring"}` | **400** (titulo vacío) |
| B2 | `{"titulo":"Título","mensaje":"","autor":"admin","curso":"Spring"}` | **400** (mensaje vacío) |
| B3 | `{"titulo":"Título","mensaje":"Texto"}` | **400** (faltan autor y curso) |

---

## C. Sin token / token inválido (401)

Sin header `Authorization` o con token inventado. Esperado: **401**.

| # | Método | URL | Headers |
|---|--------|-----|---------|
| C1 | POST | `http://localhost:8080/topicos` | Solo `Content-Type: application/json` |
| C2 | PUT | `http://localhost:8080/topicos/1` | Solo `Content-Type: application/json` |
| C3 | DELETE | `http://localhost:8080/topicos/1` | Sin headers |

Para C2, body: `{"titulo":"A","mensaje":"B","autor":"admin","curso":"Spring"}`.

---

## D. Duplicados (409)

1. Haz **POST** `http://localhost:8080/topicos` con token y body:
   ```json
   {"titulo":"Tópico único prueba","mensaje":"Mensaje único prueba","autor":"admin","curso":"Spring"}
   ```
   → Debe dar **201**.

2. Vuelve a enviar **exactamente el mismo** POST (mismo título y mensaje).
   → Debe dar **409 Conflict**.

---

## E. Paginación

1. **GET** `http://localhost:8080/topicos`  
   → **200** con `content`, `totalElements`, `totalPages`, etc.

2. **GET** `http://localhost:8080/topicos?page=0&size=2&sort=fechaCreacion,desc`  
   → **200**; en `content` deberían salir como mucho 2 tópicos y ordenados por fecha descendente.

3. **GET** `http://localhost:8080/topicos?page=99&size=10`  
   → **200**; si hay pocos datos, `content` puede estar vacío y `empty: true`.

---

## F. Detalle y 404

1. **GET** `http://localhost:8080/topicos/1`  
   → **200** con el tópico si existe, o **404** si no hay tópico con id 1.

2. **GET** `http://localhost:8080/topicos/99999`  
   → **404** (id que no existe).

---

## G. Actualizar (PUT)

1. Crea un tópico con POST y anota el `id` (ej. 1).
2. **PUT** `http://localhost:8080/topicos/1`  
   **Headers:** `Content-Type: application/json`, `Authorization: Bearer <TU_TOKEN>`  
   **Body:**
   ```json
   {"titulo":"Título actualizado","mensaje":"Mensaje actualizado","autor":"admin","curso":"Spring"}
   ```
   → **200** y el JSON del tópico con los nuevos datos.

3. **PUT** `http://localhost:8080/topicos/99999` (mismo body)  
   → **404**.

---

## H. Eliminar y luego 404

1. Crea un tópico con POST y anota el `id` (ej. 2).
2. **DELETE** `http://localhost:8080/topicos/2`  
   **Header:** `Authorization: Bearer <TU_TOKEN>`  
   → **204** sin cuerpo.

3. **GET** `http://localhost:8080/topicos/2`  
   → **404** (ya no existe).

---

## I. Duplicado en PUT (409)

1. Crea dos tópicos distintos (POST dos veces con distinto título o mensaje). Anota los ids (ej. 3 y 4).
2. **PUT** `http://localhost:8080/topicos/4` con token y body **igual** al del tópico 3 (mismo `titulo` y mismo `mensaje`).  
   → **409 Conflict** (no puede haber dos tópicos con mismo título y mensaje).

---

## Resumen rápido

- **A:** Login OK (200), login mal (401), validación login (400).
- **B:** Validación de campos al crear tópico (400).
- **C:** POST/PUT/DELETE sin token o token mal → 401.
- **D:** Mismo título+mensaje dos veces al crear → 409.
- **E:** GET con paginación y orden.
- **F:** GET por id → 200 o 404.
- **G:** PUT correcto (200) y PUT con id inexistente (404).
- **H:** DELETE y luego GET mismo id → 204 y 404.
- **I:** PUT que deja título+mensaje igual a otro tópico → 409.
