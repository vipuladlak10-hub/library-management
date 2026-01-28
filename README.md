# Library Management API

## 1. Project Title & Goal

**Library Management** is a REST API that lets you add, get, delete, and list books—storing them in memory so you can manage a catalog of books (id, title, author, year) via HTTP.

---

## 2. Setup Instructions

**Prerequisites:** Java 21+, Maven (or use the included Maven Wrapper).

From the project root (`LibraryManagement/`):

```bash
cd LibraryManagement
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

**On Linux/macOS:**

```bash
cd LibraryManagement
./mvnw clean install
./mvnw spring-boot:run
```

The API runs at **http://localhost:8080**.  
Swagger UI: **http://localhost:8080/swagger-ui.html**

**Example calls:**

- Add a book:  
  `POST http://localhost:8080/books`  
  Body (JSON):  
  `{"id": 1, "title": "The Great Gatsby", "author": "F. Scott Fitzgerald", "year": 1925}`

- Get all books:  
  `GET http://localhost:8080/books`

- Get one book:  
  `GET http://localhost:8080/books/1`

- Delete a book:  
  `DELETE http://localhost:8080/books/1`

---

## 3. The Logic (How You Thought)

### Why this approach?

- **Spring Boot + REST:** Fast to build a clear, standard REST API with minimal config.
- **In-memory `Map` in `BookService`:** No DB setup for a first version; all logic stays in one service and is easy to reason about.
- **`Book` model + Jakarta Validation:** Ensures every book has required `id`, `title`, `author`, and `year` before it’s stored.
- **Lombok:** Cuts down boilerplate (getters, setters, constructors) so the domain and API code stay readable.
- **SpringDoc OpenAPI:** Gives an interactive Swagger UI so you can try all endpoints without writing extra client code.

### Hardest bug and how it was fixed

A common issue was **404 or 500 when calling the API** without realizing the service wasn’t handling “book not found” in a REST-friendly way. The fix was to keep the current `NoSuchElementException` in `BookService` for “get by id” and “delete,” and (if you want a proper REST layer) add a `@ControllerAdvice` that maps `NoSuchElementException` to `404 Not Found` with a clear message. Another bump was **validation errors** returning a default Spring payload; making sure `@Valid` is used on `@RequestBody Book` and that the client sends valid JSON with all required fields avoids those and keeps error messages consistent.

---

## 4. Output Screenshots

*Add your proof screenshots to the `screenshots/` folder, then reference them here. Suggested captures:*

1. **Swagger UI** — `http://localhost:8080/swagger-ui.html` with the `/books` endpoints visible.
2. **Add Book** — `POST /books` (e.g. *The Great Gatsby*) and the JSON response.
3. **Get All Books** — `GET /books` returning the list of stored books.

*Once you add images to `screenshots/`, embed them like this:*

| Screenshot | Description |
|------------|-------------|
| ![Swagger UI](screenshots\screensho1.png) | Swagger UI with Library API endpoints |
| ![Add Book](screenshot\screenshot2.png) | `POST /books` request and response |
| ![Get All Books](screenshots/get-all-books.png) | `GET /books` response with book list |

---

## 5. Future Improvements

If I had **2 more days**, I would add:

1. **Persistence and optional search**
   - Use Spring Data JPA and H2 (or PostgreSQL) so books survive restarts.
   - Add search/filter (e.g. by title, author, or year) via query params or a small query DSL.

2. **API polish and clarity**
   - Global exception handler (`@ControllerAdvice`) to return `404` for “book not found” and `400` for validation errors, with consistent JSON error bodies.
   - Optional pagination for `GET /books` (e.g. `?page=0&size=10`).
   - DTOs for requests/responses so the internal `Book` entity is not exposed directly.

3. **Docs and quality**
   - Improve OpenAPI descriptions and examples for each endpoint.
   - Add a few integration tests (e.g. with `@WebMvcTest` or `MockMvc`) for the main flows: add → get → delete, and invalid input.

4. **Optional extras**
   - Simple health/readiness endpoints.
   - Dockerfile and `docker-compose` for one-command run.

These would turn the prototype into a small but production-style service without changing the core “library of books” idea.
