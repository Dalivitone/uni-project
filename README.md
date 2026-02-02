# TapTiles - Web Game (Spring Boot + PostgreSQL)

TapTiles is a Spring Boot backend for a simple browser puzzle game (Mahjong-like 2D).
It provides a REST API to store and display **scores, ratings and comments** using **PostgreSQL**.
The application features both a **Console UI** (for CLI usage) and a **Web Interface** (Thymeleaf + REST).

## Features
- REST API backend (Spring Boot)
- PostgreSQL persistence
- Scores (leaderboard-ready)
- Ratings
- Comments

## Tech Stack
Java, Spring Boot, PostgreSQL, REST

## Key Technical Features

### 1. Data Persistence & SQL Mastery
* **JDBC (Raw SQL):** Manual implementation of `SELECT`, `INSERT`, and `UPDATE` queries to handle data without frameworks (see `ScoreServiceJDBC.java`).
* **JPA (Hibernate):** Refactored services to use Entity Managers and JPQL for object-relational mapping (see `ScoreServiceJPA.java`).
* **PostgreSQL:** Used as the production database for storing persistent User Profiles, Scores, and Comments.

### 2. RESTful API Development
The backend exposes game data via JSON endpoints using Spring `@RestController`.
**Key Endpoints:**
* `GET /api/score/taptiles` - Retrieve high scores leaderboard.
* `POST /api/rating` - Submit a user rating.
* `POST /api/comment` - Add player feedback.

### 3. Quality Assurance (Testing)
Test suite located in `src/test/java`:
* **Unit Tests:** Verifying core game logic (`BoardTest`, `TileTest`).
* **Integration Tests:** Validating database CRUD operations (`ScoreServiceTest`, `CommentServiceTest`).
