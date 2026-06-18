# Jira Like Task Management System

## Base URL

http://localhost:8080

---

# User APIs

## Create User

POST /api/users

Request

{
"name": "Sachin",
"email": "sachin@gmail.com",
"role": "ADMIN"
}

Response

{
"success": true,
"message": "User created successfully",
"data": {
"id": 1,
"name": "Sachin",
"email": "sachin@gmail.com",
"role": "ADMIN"
}
}

---

## Get User By Id

GET /api/users/{id}

Example

GET /api/users/1

---

## Get All Users

GET /api/users

---

## Get Users By Role

GET /api/users/role/DEVELOPER

---

## Update User

PUT /api/users/{id}

Request

{
"name": "Rahul Updated",
"email": "rahul@gmail.com",
"role": "DEVELOPER"
}

---

## Delete User

DELETE /api/users/{id}

----------------------------------------------------

# Project APIs

## Create Project

POST /api/projects

Request

{
"name": "Jira Clone",
"description": "Task Management System",
"createdByUserId": 2
}

---

## Get Project By Id

GET /api/projects/1

---

## Get All Projects

GET /api/projects

---

## Get Projects By Creator

GET /api/projects/creator/2

---

## Update Project

PUT /api/projects/1

---

## Delete Project

DELETE /api/projects/1

---

## Project Progress

GET /api/projects/1/progress

Response

{
"success": true,
"message": "Project progress retrieved successfully",
"data": {
"projectId": 1,
"projectName": "Jira Clone",
"totalTasks": 20,
"completedTasks": 15,
"progressPercentage": 75.0
}
}

----------------------------------------------------

# Task APIs

## Create Task

POST /api/tasks

Request

{
"title": "Create REST APIs",
"description": "Develop User APIs",
"status": "OPEN",
"priority": "HIGH",
"assignedUserId": 3,
"projectId": 1,
"dueDate": "2026-07-10"
}

---

## Get Task By Id

GET /api/tasks/1

---

## Get All Tasks

GET /api/tasks?page=0&size=10&sortBy=id&sortDirection=asc

---

## Update Task

PUT /api/tasks/1

---

## Delete Task

DELETE /api/tasks/1

---

## Get Tasks By Project

GET /api/tasks/project/1

---

## Get Tasks By User

GET /api/tasks/user/3

---

## Get Tasks By Status

GET /api/tasks/status/OPEN

---

## Search Tasks

GET /api/tasks/search?keyword=api&page=0&size=10

---

## Filter Tasks

POST /api/tasks/filter?page=0&size=10

Request

{
"status": "OPEN",
"priority": "HIGH",
"projectId": 1,
"assignedUserId": 3,
"keyword": "api"
}

---

## Get Overdue Tasks

GET /api/tasks/overdue

----------------------------------------------------

# Task Comment APIs

## Add Comment

POST /api/tasks/1/comments

Request

{
"userId": 3,
"commentText": "API implementation started."
}

---

## Get Comments By Task

GET /api/tasks/1/comments

---

## Get Comments By User

GET /api/tasks/comments/user/3

---

## Delete Comment

DELETE /api/tasks/comments/1

----------------------------------------------------

# Task Activity APIs

## Get Task Activities

GET /api/task-activities/task/1

---

## Get Activities By User

GET /api/task-activities/user/3

----------------------------------------------------

# Dashboard API

## Get Dashboard Metrics

GET /api/dashboard

Response

{
"success": true,
"message": "Dashboard metrics retrieved successfully",
"data": {
"totalUsers": 10,
"totalProjects": 5,
"totalTasks": 50,
"openTasks": 10,
"inProgressTasks": 15,
"blockedTasks": 5,
"completedTasks": 20,
"overdueTasks": 3,
"completionPercentage": 40.0
}
}