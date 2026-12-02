---
applyTo: "**/controller/**"
---

# Zasady dla kontrolerów REST

- Używaj wyłącznie adnotacji `@RestController` oraz `@RequestMapping` na poziomie klasy z bazową ścieżką API (np. `/api/...`).
- Kontroler odpowiada wyłącznie za obsługę żądania HTTP, walidację danych (`@Valid`) oraz delegowanie pracy do warstwy serwisu.
- Nie umieszczaj w kontrolerze logiki biznesowej, bezpośrednich zapytań do repozytorium ani ręcznego budowania odpowiedzi błędów – wyjątki przekazuj do `@RestControllerAdvice`.
- Przyjmuj i zwracaj obiekty DTO (np. `record`), a nie encje JPA.
- Zwracaj odpowiednie typy i kody statusu HTTP (`ResponseEntity<T>`, `200 OK`, `201 Created`, `204 No Content`).