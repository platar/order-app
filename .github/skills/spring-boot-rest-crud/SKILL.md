---
name: spring-boot-rest-crud
description: Tworzy spójny moduł CRUD REST (Controller, Service, Repository, DTO, wyjątki i testy) w Java 21, Spring Boot i Maven.
---

# Skill: Spring Boot REST CRUD (Java 21 + Maven)

Stosuj tę procedurę, gdy użytkownik prosi o utworzenie lub rozbudowanie zasobu REST CRUD w projekcie Maven z Javą 21 i Spring Boot.

## Kroki realizacji

1. **Model danych i repozytorium (`JpaRepository`):**
   - Utwórz lub zaktualizuj encję JPA (`@Entity`) oraz dedykowane repozytorium rozszerzające `JpaRepository<Entity, Long>`.
   - Nie expose'uj encji JPA bezpośrednio w sygnaturach metod kontrolera REST.

2. **Kontrakty DTO (`record`):**
   - Zdefiniuj obiekty żądań i odpowiedzi jako Java `record` (np. `<Resource>Request`, `<Resource>Response`), wraz z adnotacjami walidacji `jakarta.validation.constraints.*`.

3. **Logika biznesowa i transakcje (`@Service`):**
   - Zaimplementuj metody odczytu, tworzenia, pełnej aktualizacji oraz usuwania w klasie `@Service`.
   - Używaj `@Transactional` (oraz `@Transactional(readOnly = true)` przy operacjach odczytu) i rzucaj czytelne wyjątki domenowe (np. brak zasobu po ID).

4. **Warstwa HTTP (`@RestController`):**
   - Wystaw endpointy RESTful (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`) z walidacją `@Valid` i odpowiednimi statusami HTTP (`200`, `201`, `204`, `400`, `404`).
   - Upewnij się, że obsługa błędów trafia do `@RestControllerAdvice`.

5. **Testy i weryfikacja (`mvn test`):**
   - Dodaj testy (np. `@WebMvcTest` lub `@SpringBootTest`) sprawdzające ścieżkę sukcesu oraz przypadki błędne (`404`, `400`).
   - Podaj komendy `mvn test` oraz `mvn spring-boot:run` wraz z krótkim przykładem wywołania `curl`.