# Instrukcje projektu – Java 21, Spring Boot i Maven

## Środowisko i budowanie
- Używaj **Java 21** oraz **Maven** (`pom.xml`, Maven Wrapper `./mvnw` / `mvnw.cmd`).
- Wykorzystuj nowoczesne możliwości Javy 21 tam, gdzie poprawiają czytelność i bezpieczeństwo typów (np. `record` dla niezmiennych DTO, `switch` expression, pattern matching).
- Trzymaj konfigurację w `src/main/resources/application.yml` lub `application.properties` z wyraźnym rozdzieleniem środowisk (np. profile `dev`, `test`).

## Architektura i warstwy
- Zachowuj czysty podział odpowiedzialności między warstwami: **Controller** (warstwa HTTP) -> **Service** (logika biznesowa i transakcje) -> **Repository** (dostęp do danych przez Spring Data JPA `JpaRepository`).
- Nie umieszczaj logiki biznesowej w kontrolerach ani zapytań/operacji domenowych bezpośrednio w kontrolerach.
- Oznaczaj metody lub klasy serwisu modyfikujące stan adnotacją `@Transactional` (z `readOnly = true` dla operacji tylko do odczytu, jeśli to uzasadnione).

## REST API, DTO i obsługa błędów
- Na wejściu i wyjściu endpointów REST używaj dedykowanych obiektów DTO (preferowanie `record`), aby nie eksponować bezpośrednio encji JPA.
- Waliduj dane wejściowe adnotacjami Bean Validation (`jakarta.validation.constraints.*`) oraz `@Valid` w kontrolerze.
- Zwracaj adekwatne kody statusu HTTP (`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`).
- Centralizuj obsługę wyjątków w `@RestControllerAdvice` i zwracaj spójny format błędu.

## Testy i styl kodu
- Pisz czytelny, idiomatyczny kod w języku angielskim dla nazw klas, metod, pól i zmiennych; komentarze i dokumentację dopasuj do języka używanego w repozytorium/rozmowie.
- Dodawaj testy jednostkowe i integracyjne uruchamiane przez `mvn test` (np. JUnit 5, Mockito, `@WebMvcTest` lub `@SpringBootTest`).
- Nie wprowadzaj zbędnych zależności ani nadmiarowych abstrakcji, jeśli nie wynikają z wymagania.