# Demo — Auth API (Spring Boot + Hexagonal)

API de autenticación (registro e inicio de sesión) con JWT, desarrollada con **Spring Boot 4.0.6**, **Java 21** y **Arquitectura Hexagonal (Puertos y Adaptadores)**.

---

## Requisitos

- Java 21+
- MySQL 8+
- Maven (o usar `mvnw` incluido)

---

## Configuración

### Variables de entorno

Crear las siguientes variables de entorno antes de ejecutar:

| Variable | Descripción | Valor ejemplo |
|---|---|---|
| `DB_PASSWORD` | Contraseña de MySQL | `mi_password_segura` |
| `DB_USERNAME` | Usuario de MySQL (opcional, default: `root`) | `root` |
| `JWT_SECRET` | Clave secreta para firmar JWT (mínimo 256 bits) | `clave_super_segura_de_256_bits` |

### Base de datos

La aplicación usa MySQL en `localhost:3306` con base de datos `empresa_v`.  
Si no existe, créala:

```sql
CREATE DATABASE empresa_v;
```

---

## Ejecución

```bash
./mvnw spring-boot:run
```

El servidor inicia en `http://localhost:8082`.

---

## Endpoints

| Método | Ruta | Descripción | Autenticación |
|---|---|---|---|
| `POST` | `/api/auth/register` | Registrar nuevo usuario | ❌ No |
| `POST` | `/api/auth/login` | Iniciar sesión | ❌ No |

### Ejemplo: `POST /api/auth/register`

```json
{
  "correo": "usuario@ejemplo.com",
  "password": "miPassword123",
  "nombres": "Juan",
  "apellidos": "Pérez"
}
```

**Respuesta exitosa (200):**

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "correo": "usuario@ejemplo.com",
  "nombres": "Juan"
}
```

### Ejemplo: `POST /api/auth/login`

```json
{
  "correo": "usuario@ejemplo.com",
  "password": "miPassword123"
}
```

**Respuesta exitosa (200):**

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "correo": "usuario@ejemplo.com",
  "nombres": "Juan"
}
```

---

## Arquitectura

```
com.empresa.demo/
├── aplicacion/                  ← Lógica de negocio
│   ├── dto/                     ← AuthResponse, LoginRequest, RegistrarRequest
│   ├── puertos/entrada/         ← LoginUseCase, RegistrarUseCase
│   ├── puertos/salida/          ← PasswordEncoder, TokenProvider, UsuarioWebRepositorio
│   └── service/                 ← LoginServicio, RegistrarServicio
├── domain/
│   └── entities/                ← UsersWeb (POJO puro)
├── infraestructura/
│   ├── configurationSec/        ← SecurityConfig, JwtAuthFilter
│   ├── entrada/restcontroller/  ← AuthController
│   └── salida/
│       ├── persistence/         ← Entity, JPA Repository, Mapper, Adapter
│       └── security/            ← BcryptPasswordEncoderAdapter, JwtTokenProviderAdapter
└── DemoApplication.java
```

### Regla de dependencia

```
Domain ← Application ← Infrastructure
```

---

## Tecnologías

| Tecnología | Versión |
|---|---|
| Spring Boot | 4.0.6 |
| Spring Data JPA | — |
| Spring Security | — |
| Spring Web | — |
| Spring Validation | — |
| Java JWT (jjwt) | 0.12.6 |
| MySQL Connector | — |
| Lombok | — |
| Java | 21 |

---

## Estado del proyecto

- [x] Registro de usuarios con hash BCrypt
- [x] Inicio de sesión con generación de JWT
- [x] Filtro JWT para autenticación en rutas protegidas
- [x] Arquitectura hexagonal implementada
- [x] Validación de unicidad de correo (a nivel BD y aplicación)
- [x] Secretos externalizados a variables de entorno
- [ ] Validación de entrada con `@Valid`/`@NotBlank`/`@Email`
- [ ] Manejador global de excepciones (`@ControllerAdvice`)
- [ ] Rate limiting en login
- [ ] Refresh tokens
- [ ] HTTPS
