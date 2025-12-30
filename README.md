# Journal App - Spring Boot REST API

A simple **Journal Application** built with **Spring Boot** that demonstrates a REST API for creating, reading, updating, and deleting journal entries.

---

## Features

- Create a journal entry
- Retrieve all journal entries
- Retrieve a single entry by ID
- Update a journal entry by ID
- Delete a journal entry by ID
- Simple in-memory storage (using `HashMap`)
- Tested with Postman

---

## Technology Stack

- Java 22
- Spring Boot 3.5.9
- Maven
- Postman (for API testing)

---

## API Endpoints

| Method | Endpoint                | Description                  |
|--------|------------------------|------------------------------|
| GET    | `/journal`             | Get all journal entries      |
| POST   | `/journal`             | Create a new journal entry   |
| GET    | `/journal/id/{id}`     | Get a journal entry by ID    |
| PUT    | `/journal/id/{id}`     | Update a journal entry by ID |
| DELETE | `/journal/id/{id}`     | Delete a journal entry by ID |

---

## Getting Started

### Prerequisites

- Java 22
- Maven
- Git

### Run Locally

1. Clone the repository:
   ```bash
   git clone https://github.com/shelkesamruddhi715-jpg/journal-App.git
