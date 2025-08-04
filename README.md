# 🏆 CoderHack Leaderboard API

A RESTful API built using **Spring Boot** and **MongoDB** to manage a coding contest leaderboard for a single contest. This service allows user registration, score updates, and automatic badge assignment based on scores. Data is persisted in MongoDB, and the application follows a clean layered architecture.

## 🧪 API Testing Collections

You can explore and test all available endpoints using the Postman collection:

🔗 **[Importer Link to Postman Collection](https://www.postman.com/navigation-participant-9941289/collections/collection/g8079hg/coderhack-leaderboard-api?action=share&creator=37160902)**

### How to Import:

1. Launch Postman.
2. Click **Import** → Select **Link** tab.
3. Paste the URL above.
4. Click **Continue**, then **Import**.

Once imported, you'll find all example endpoint requests, including edge cases like invalid score ranges or duplicate registrations.

---

## 📌 Features

- Register users to the coding contest
- Retrieve user(s) with score-based sorting
- Update scores with auto-assigned badges
- Delete registered users
- Input validation and proper error handling
- Layered architecture: Controller, Service, Entity, Repository
- Includes basic JUnit test cases

📋 Snapshot of Included Requests

| Request Name                             | Description                              | Operations Covered                  |
| ---------------------------------------- | ---------------------------------------- | ----------------------------------- |
| **Create User - Valid**            | Register a new user with valid input     | `POST /users`                     |
| **Create User - Duplicate ID**     | Try registering same `userId`twice     | `POST /users`→`409`            |
| **Create User - Missing Username** | Omit `username`field                   | `POST /users`→`400`            |
| **Update Score - Valid**           | Update score with valid range (e.g., 45) | `PUT /users/{userId}`             |
| **Update Score - Invalid Field**   | Attempt updating non-score field         | `PUT /users/{userId}`→`400`    |
| **Update Score - Out of Range**    | Try score above 100 or below 0           | `PUT /users/{userId}`→`400`    |
| **Get User by ID**                 | Retrieve existing user details           | `GET /users/{userId}`             |
| **Get User - Not Found**           | Query a non-existent user                | `GET /users/{userId}`→`404`    |
| **Get All Users Sorted**           | List all users sorted by ascending score | `GET /users`                      |
| **Delete User**                    | Remove an existing user                  | `DELETE /users/{userId}`          |
| **Delete User - Not Found**        | Attempt to delete non-existent user      | `DELETE /users/{userId}`→`404` |

---

## 🚀 Technology Stack

- Java
- Spring Boot
- Spring Web
- Spring Data MongoDB
- MongoDB
- JUnit 5
- Gradle
- Insomnia/Postman for API testing

---
