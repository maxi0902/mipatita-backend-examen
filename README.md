# MiPatita API — Backend (Spring Boot)

**Examen Final Transversal · Desarrollo Fullstack II**

API REST de MiPatita Shop: productos (CRUD completo) y autenticación con JWT y roles.

## Tecnologías

Spring Boot 4 · Maven · Spring Data JPA · SQLite · Lombok · Spring Security · JWT (jjwt) · Swagger

## Cómo ejecutar

Requisitos: **Java 17 o superior** (recomendado 21).

```powershell
.\mvnw.cmd spring-boot:run
```

- API: http://localhost:8080/api
- Swagger (documentación y pruebas): http://localhost:8080/swagger-ui.html
- Base de datos: el archivo `mipatita.db` se crea solo al arrancar. Para dejar los datos como nuevos, se apaga el backend, se borra `mipatita.db` y se vuelve a levantar.

## Endpoints

| Método | Ruta | Acceso |
|---|---|---|
| POST | `/api/auth/login` | Público |
| GET | `/api/auth/yo` | Con sesión |
| GET | `/api/productos` · `/api/productos/{id}` | Público |
| POST | `/api/productos` | Solo ADMIN |
| PUT | `/api/productos/{id}` | Solo ADMIN |
| DELETE | `/api/productos/{id}` | Solo ADMIN |

Usuarios de prueba: `admin@mipatita.cl` / `Admin123` (ADMIN) · `cliente@mipatita.cl` / `Cliente123` (CLIENTE)

## Estructura

```
src/main/java/cl/mipatita/
├── MiPatitaApplication.java   punto de entrada
├── config/       CORS, Swagger y datos de ejemplo
├── controller/   controladores REST
├── dto/          datos de entrada y salida del login
├── exception/    excepciones y manejo global de errores
├── model/        entidades JPA
├── repository/   repositorios Spring Data
├── security/     JWT y reglas de Spring Security
└── service/      lógica de negocio
```

## Integrantes

| Rol | Nombre | Usuario GitHub |
|---|---|---|
| P1 · Backend | Maximiliano Morales | maxi0902 |
| P2 · Sesión y rutas protegidas | Rodrigo Valdivia | Rodrigo |
| P3 · CRUD y React-Bootstrap | Constanza Sarmiento | truki |
| P4 · Tests, Git e informe | Camila Cornejo | Rachelc-crypto |
