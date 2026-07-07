# Movie Database API - Documentation

The **Movies API** is a robust Spring Boot application designed to manage a comprehensive database of movies, genres, and actors. It allows users to interact with the database by creating, retrieving, updating, and deleting entries, along with managing relationships between movies, genres, and actors. Additionally, the API offers sorting, searching, and filtering capabilities, ensuring an efficient and user-friendly experience.

## Key Features

- **CRUD Operations:** Create, read, update, and delete entries for movies, genres, and actors.
- **Relationship Management:** Manage associations between movies, genres, and actors (e.g., link movies to genres or associate actors with movies).
- **Search & Filtering:** Find movies, genres, or actors by name, title, or year, with support for partial, case-insensitive matches.
- **Sorting:** Automatically sorts entries alphabetically, with pagination to view entries in manageable chunks (default 20 per page).
- **Validation:** Prevents deletion of entries that are associated with other entities, ensuring data integrity. This behavior can be overridden if needed.
- **Sample Database:** A sample database is included for testing and practice.

## Getting Started

### Prerequisites
- **Java 21**
- **SQLite** for database storage

### Setup

1. Navigate to your desired directory.
2. Clone the repository with the following command:
   ```bash
   git clone https://gitea.kood.tech/robertmartin/kmdb
   ```

### Running the Program

1. Navigate to the `movies-api` directory.
2. Start the application using the following command:
   ```bash
   mvn spring-boot:run
   ```
3. Once the program is running, access the API via [http://localhost:8080/api](http://localhost:8080/api) in POSTMAN.
4. To stop the server, press **Ctrl + C** or **Cmd + C** on macOS.

### Database Configuration

By default, the database is named **movies.db** and located in the `database` folder. To create a new database, follow these steps:

1. Go to the `src/main/resources` folder.
2. Open the `application.properties` file.
3. Modify the `spring.datasource.url` line to change the database name:
   ```properties
   spring.datasource.url=jdbc:sqlite:database/[your-database-name].db
   ```

## Usage Instructions

### Movies

To manage movie entries, use the following endpoints:

| Endpoint                     | Description |
| ---------------------------- | ----------- |
| `/api/movies`                 | Retrieve a list of all movies (default 20 per page). |
| `/api/movies/{movieId}`       | Retrieve a specific movie by its ID. |
| `/api/movies/search?title={movieTitle}` | Search movies by title or keyword (case-insensitive, partial matches). |
| `/api/movies/{movieId}/actors` | List all actors associated with a specific movie. |
| `/api/movies`                 | Add a new movie with optional actors and genres. |
| `/api/movies/{movieId}`       | Update an existing movie's details (e.g., title, release year). |
| `/api/movies/{movieId}`       | Delete a movie from the database (removes associations if specified). |


    > For example:
    > {
    > "name": "The Gladiator 2",
    > "releaseYear": "2024",
    > "duration": "155",
    >  "genres": [
    >   {
    >     "id": 1,
    >     "name": "Thriller"
    >   }
    >],
    >  "actors": [{ 
    >     "id": 3,
    >     "name": "Charlie Sheen",
    >     "birthDate": "1965-11-02"    
    >}]
    >}

### Genres

Use the following endpoints for genre management:

| Endpoint                     | Description |
| ---------------------------- | ----------- |
| `/api/genres`                 | Retrieve a list of all genres. |
| `/api/genres/{genreId}`       | Retrieve a specific genre by ID. |
| `/api/genres`                 | Add a new genre, with optional associated movies. |
| `/api/genres/{genreId}`       | Update a genre's name or associated movies. |
| `/api/genres/{genreId}`       | Delete a genre from the database. |

- User must fill in the field named name.

    > For example:
    >
    > {
    >
    > "name": "Satire"
    >
    > }

### Actors

Manage actor entries using these endpoints:

| Endpoint                     | Description |
| ---------------------------- | ----------- |
| `/api/actors`                 | Retrieve a list of all actors. |
| `/api/actors/{actorId}`       | Retrieve a specific actor by ID. |
| `/api/actors/search?name={actorName}` | Search for actors by name (supports partial matches). |
| `/api/actors`                 | Add a new actor, optionally associating them with movies. |
| `/api/actors/{actorId}`       | Update actor details (e.g., name, birth date, movies). |
| `/api/actors/{actorId}`       | Delete an actor from the database. |

- User must fill in the fields named name and birthDate.

    > For example:
    >
    > {
    >
    > "name": "Bruce Willis",
    >
    > "birthDate" : "1955-03-19",
    > }

### Error Handling

The API provides meaningful error responses with status codes:

| Status Code | Meaning |
| ----------- | ------- |
| `400 BAD_REQUEST` | Invalid input or missing fields (e.g., incorrect date format). |
| `404 NOT_FOUND` | Item not found (e.g., attempting to delete a non-existent entry). |
| `409 CONFLICT` | Conflict due to duplicate entries (e.g., adding an actor with the same name). |
---

This documentation includes the necessary functionality to interact with the Movie Database API using Postman or similar tools.