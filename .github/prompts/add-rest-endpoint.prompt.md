---
description: Dodaje nowy endpoint REST w Spring Boot (Java 21, Maven) z DTO, walidacją i testem
---

Dodaj nowy endpoint REST do istniejącej aplikacji w **Java 21**, **Spring Boot** i **Maven**.

Podaj lub dopasuj do kontekstu:
- metodę HTTP i ścieżkę (np. `PATCH /api/orders/{id}/status`),
- DTO wejściowe i wyjściowe (jako Java `record`),
- logikę w warstwie serwisu (`@Service`, `@Transactional`).

Wymagania:
1. Nie umieszczaj logiki biznesowej w kontrolerze – deleguj ją do warstwy serwisu.
2. Zastosuj walidację danych wejściowych (`@Valid` oraz odpowiednie adnotacje `jakarta.validation.constraints.*`).
3. Zwracaj właściwy kod statusu HTTP (`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`) oraz obsłuż wyjątki w `@RestControllerAdvice`, jeśli jest to potrzebne.
4. Dopisz test (np. z użyciem `@WebMvcTest` lub `@SpringBootTest`) uruchamiany przez `mvn test`.

Na końcu podaj krótki przykład wywołania `curl` oraz komendę uruchomienia testów.