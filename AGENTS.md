# AI Coding Agent Guidelines for test2

## Architecture Overview
This is a Spring Boot 3 application using layered architecture:
- **API Layer**: REST controllers in `features/*/api/` (e.g., `NoteController`)
- **Service Layer**: Business logic in `features/*/service/` (e.g., `NoteService`)
- **Domain Layer**: JPA entities, repositories, specifications in `features/*/domain/` (e.g., `Note`, `NoteRepository`, `NoteSpecification`)
- **DTO Layer**: Request/response objects in `features/*/dto/` (e.g., `NoteDTO`, `NoteSaveDTO`)
- **Mapper Layer**: MapStruct interfaces in `features/*/mapper/` and shared mappers in `shared/mapper/`

Shared components in `shared/` provide reusable patterns for pagination, exceptions, persistence, and time handling.

## Key Patterns
- **Entities**: Extend `BaseEntityId` for auditing (createdAt/updatedAt), optimistic locking (version), and business IDs (externalId as UUID). Use `id` (Long) for internal DB references.
- **DTOs**: Use records for immutability. Apply Jakarta validation annotations (e.g., `@NotBlank`, `@Size`).
- **Mapping**: Use MapStruct with `@Mapper(componentModel = "spring")`. Leverage `TimeMapper` for timezone conversions to Europe/Rome.
- **Pagination**: Use `PageableRequestRecord` for requests, `PageResponse<T>` for responses. Custom sort syntax: `field` (asc), `-field` (desc), `field,asc/desc`.
- **Exceptions**: Throw `BusinessException(code, message, userVisible)` for business errors. Handled globally via `GlobalExceptionHandler` returning ProblemDetail with errorCode and userVisible properties.
- **Specifications**: Use JPA Criteria API with metamodel (`Note_`) for dynamic queries (e.g., `NoteSpecification.byFilter`).
- **Time Handling**: Store times as Instant (auditing) or LocalDateTime/OffsetDateTime. Convert to OffsetDateTime in DTOs using `TimeMapper`.

## Development Workflows
- **Build**: Run `./mvnw clean compile` to process annotations (MapStruct, Lombok, Hibernate metamodel).
- **Run Locally**: Use `./mvnw spring-boot:run -Dspring.profiles.active=dev` for dev profile (shows SQL). Requires Postgres via `docker compose up`.
- **Database**: DDL auto-update in dev/prod profiles. Flyway migrations in `src/main/resources/db/migration/` (none yet).
- **Testing**: Use Testcontainers for integration tests. Run `./mvnw test`.
- **Configuration**: Override in `application-dev.yml`/`application-prod.yml`. Datasources use env vars (`YOUR_USERNAME`, `YOUR_PASSWORD`).

## Conventions
- Package structure: `com.test2.app.features.<feature>.<layer>`
- Logging: Use `@Slf4j` with structured logs including traceId/spanId.
- Transactions: `@Transactional` on services; `@Transactional(readOnly = true)` for queries.
- Validation: Centralized in DTOs; handled by `GlobalExceptionHandler` as 400 Bad Request.
- External Dependencies: Postgres (via Docker Compose), OpenAPI docs at `/swagger-ui.html`, Actuator endpoints for monitoring.

## Examples
- Add a new feature: Create `features/newfeature/` with api, domain, dto, mapper, service subpackages, mirroring `features/note/`.
- Custom query: Extend `NoteSpecification` with new predicates using `root.get(Note_.field)`.
- New endpoint: Add to controller, delegate to service, use shared mappers for pagination/time.</content>
<parameter name="filePath">C:\Users\mario\IdeaProjects\test2\AGENTS.md
