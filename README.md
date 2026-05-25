# url-shortener-quick

[![Java](https://img.shields.io/badge/Java-21-%23ED8B00?logo=openjdk)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-%236DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9-%23C71A36?logo=apachemaven)](https://maven.apache.org/)
[![H2](https://img.shields.io/badge/H2-2.4-%230078D4?logo=h2)](https://www.h2database.com/)
[![License](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

Acortador de URLs construido con **Spring Boot 4**, **Java 21** y arquitectura **Hexagonal (Ports & Adapters)**, siguiendo principios **SOLID**, **Clean Code** y **Event-Driven Design**.

```
POST /api/v1/urls  →  Acorta una URL
GET  /{shortCode}  →  Redirecciona (302)
GET  /api/v1/urls  →  Lista todas las URLs
```

---

## Stack

| Capa          | Tecnología |
|---------------|------------|
| Lenguaje      | Java 21 |
| Framework     | Spring Boot 4.0.5 |
| Base de datos | H2 (en memoria, consola web en `/h2-console`) |
| Persistencia  | Spring Data JPA + Hibernate 7 |
| Build         | Maven 3.9 / Maven Wrapper |
| Testing       | JUnit 5 + Mockito |

---

## Arquitectura

```
src/main/java/com/vgb/dev/urlshortenerquick/
├── domain/                  ← Núcleo del dominio (sin dependencias externas)
│   ├── model/               ← Url, ShortCodeGenerator, eventos de dominio
│   ├── exception/           ← UrlNotFoundException, InvalidUrlException
│   └── ports/
│       ├── in/              ← ShortenUrlUseCase, ResolveUrlUseCase
│       └── out/             ← UrlRepositoryPort, EventPublisherPort
├── application/
│   └── service/             ← ShortenUrlService, ResolveUrlService
└── infrastructure/
    ├── adapter/
    │   ├── inbound/rest/    ← UrlController, DTOs, GlobalExceptionHandler
    │   └── out/persistence/ ← JPA Entity, Spring Data, Adapter
    ├── event/               ← SpringEventPublisherAdapter
    └── config/              ← UrlShortenerConfig (wiring de beans)
```

### Principios aplicados

| Principio | Implementación |
|-----------|---------------|
| **S**ingle Responsibility | Cada clase tiene una única razón de cambio |
| **O**pen/Closed | Extensible vía eventos de dominio sin modificar código existente |
| **L**iskov Substitution | Interfaces bien definidas y sustituibles |
| **I**nterface Segregation | Puertos separados por funcionalidad |
| **D**ependency Inversion | El dominio no depende de la infraestructura |

### Event-Driven Design

Se disparan eventos de dominio que fluyen a través de un `EventPublisherPort`:

```
ShortenUrlService  ──→  UrlCreatedEvent  ──→  EventPublisherPort  ──→  Spring ApplicationEventPublisher
ResolveUrlService  ──→  UrlAccessedEvent  ──→  EventPublisherPort  ──→  Spring ApplicationEventPublisher
```

---

## Empezar

```bash
git clone <repo-url>
cd url-shortener-quick
./mvnw spring-boot:run
```

La app arranca en `http://localhost:8080` con un dataset precargado para probar inmediatamente.

### Dataset inicial

| Código | URL destino | Clicks |
|--------|-------------|--------|
| `github` | https://github.com/anomalyco/opencode | 42 |
| `spring` | https://docs.spring.io/spring-boot | 15 |
| `hacker` | https://news.ycombinator.com | 7 |
| `baeldng` | https://www.baeldung.com | 0 |

---

## API

### Acortar una URL

```bash
curl -X POST http://localhost:8080/api/v1/urls \
  -H "Content-Type: application/json" \
  -d '{"url":"https://example.com"}'
```

```json
{
  "shortCode": "aB3xK9m",
  "shortUrl": "http://localhost:8080/aB3xK9m"
}
```

### Redireccionar

```bash
curl -v http://localhost:8080/github
# HTTP/1.1 302 Found
# Location: https://github.com/anomalyco/opencode
```

### Listar URLs

```bash
curl http://localhost:8080/api/v1/urls
```

```json
[
  {
    "id": 1,
    "originalUrl": "https://github.com/anomalyco/opencode",
    "shortCode": "github",
    "createdAt": "2026-05-25T23:30:04",
    "clickCount": 42
  }
]
```

### Errores

```json
{
  "error": "Not Found",
  "message": "URL not found for code: xyz",
  "timestamp": "2026-05-25T23:30:00"
}
```

| Código | Situación |
|--------|-----------|
| `400`  | URL inválida (sin `http://` o `https://`) |
| `404`  | Código corto no encontrado o expirado |
| `500`  | Error interno |

---

## Tests

```bash
./mvnw test
```

**28 tests** — unitarios (dominio, servicios) + integración (controller REST con MockMvc).

| Test | Clase |
|------|-------|
| Creación, expiración, clicks | `UrlTest` |
| Generación de códigos | `ShortCodeGeneratorTest` |
| Acortar URL (casos borde) | `ShortenUrlServiceTest` |
| Resolver URL (no encontrado, expirado, clicks) | `ResolveUrlServiceTest` |
| Controller REST + exception handler | `UrlControllerTest` |
| Dataset precargado | `DataInitializationTest` |
| Contexto Spring Boot | `UrlShortenerQuickApplicationTests` |

---

## Consola H2

```
http://localhost:8080/h2-console
```

| Campo | Valor |
|-------|-------|
| JDBC URL | `jdbc:h2:mem:testdb` |
| User | `sa` |
| Password | `password` |

---

## Licencia

MIT
