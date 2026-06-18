# Jira Like Task Management System

## Project Overview

Jira Like Task Management System is a Spring Boot 3 backend application that enables teams to manage 
projects, tasks, comments, and activity tracking. The system allows users to create projects, 
assign tasks, track progress, add comments, and maintain task audit history.

---

## Features

### User Management
- Create User
- Update User
- View User Details
- Delete User
- Get Users By Role

### Project Management
- Create Project
- Update Project
- Delete Project
- View Projects
- Project Progress Calculation

### Task Management
- Create Task
- Assign Task to User
- Update Task Status
- Update Task Priority
- Delete Task
- Search Tasks
- Filter Tasks
- Pagination & Sorting
- Overdue Task Detection

### Task Comments
- Add Comments
- View Comments by Task
- View Comments by User
- Delete Comments

### Activity Tracking
- Task Activity History
- Status Change Tracking
- Priority Change Tracking
- Assignment Tracking
- Comment Tracking

### Dashboard
- Total Users
- Total Projects
- Total Tasks
- Open Tasks
- In Progress Tasks
- Blocked Tasks
- Completed Tasks
- Overdue Tasks
- Completion Percentage

---

## Technology Stack

- Java 17
- Spring Boot 3.5.13
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Swagger / OpenAPI
- SLF4J Logging

---

## Project Structure

```text
src/main/java/com/taskmanagement

├── controller
├── service
│   └── impl
├── repository
├── entity
├── dto
│   ├── request
│   └── response
├── mapper
├── specification
├── exception
├── enums
├── config
└── TaskManagementApplication
```

---

## Database Setup

### Create Database

```sql
CREATE DATABASE jira_task_management;
```

### Update application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jira_task_management
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## Run the Application

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd jira-task-management-system
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Or run:

```text
TaskManagementApplication.java
```

from IntelliJ IDEA.

---

## Swagger Documentation

After application startup:

### Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON

```text
http://localhost:8080/v3/api-docs
```

---

## Sample Data

Sample data is provided in:

```text
src/main/resources/data.sql
```

The application automatically inserts sample users, projects, tasks, comments, and activities during startup.

---

## API Testing

Use:

- Swagger UI
- Postman Collection

Postman collection file:

```text
postman/Jira_Task_Management_Postman_Collection.json
```

---

## Database Schema

The following ER Diagram represents the database structure of the application.

![Database Schema](docs/database-schema.png)

---

## Author

Sachin

Enterprise Backend Assignment – Jira Like Task Management System