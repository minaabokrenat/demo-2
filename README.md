#To-DO-List

## **my name**
- Mina Abo Krenat


# Task Management System (Spring Boot + PostgreSQL + Frontend)

A simple **Task Management System** that follows a clean layered architecture:
- **Frontend (Presentation Layer):** HTML / CSS / JavaScript
- **Backend (Business Logic Layer):** Java + Spring Boot (REST API)
- **Database (Data Layer):** PostgreSQL + Spring Data JPA (Hibernate)

The project supports full **CRUD** operations (Create, Read, Update, Delete) on tasks.

---

## Main Features
- Add a new task
- View all tasks
- View a single task by ID
- Update an existing task
- Delete a task
- Task fields: title, description, status, priority, due date

---

## Technologies
- Java 17+
- Spring Boot
- Spring Web (REST)
- Spring Data JPA (Hibernate)
- PostgreSQL
- HTML / CSS / JavaScript

---

## Task Model
Each task includes:

| Field | Type | Description |
|------|------|-------------|
| id | Long | Auto-generated primary key |
| title | String | Task title |
| description | String | Task details |
| status | Enum | TODO / IN_PROGRESS / DONE |
| priority | Enum | LOW / MEDIUM / HIGH |
| dueDate | LocalDate | Due date (YYYY-MM-DD) |

---

## Project Structure
> Package name might be `com.taskmanager` (or according to your project)


