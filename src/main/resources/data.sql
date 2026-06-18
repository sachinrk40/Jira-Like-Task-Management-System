-- USERS

INSERT INTO users(name, email, role, created_at)
VALUES(
       'Sachin',
       'sachin@gmail.com',
       'ADMIN',
       NOW()
      ),
      (
       'Deepak',
       'deepak@gmail.com',
       'PROJECT_MANAGER',
       NOW()
      ),
      (
       'Rahul',
       'rahul@gmail.com',
       'DEVELOPER',
       NOW()
      ),
      (
       'Priya',
       'priya@gmail.com',
       'TESTER',
       NOW()
      );


-- PROJECTS

INSERT INTO projects(project_name, description, created_by, created_at)
VALUES(
       'Jira Clone',
       'Enterprise Task Management System',
       2,
       NOW()
      ),
      (
       'Inventory Management',
       'Inventory Management Backend Project',
       2,
       NOW()
      );


-- TASKS

INSERT INTO tasks(title, description, status, priority, assigned_user_id,
                            project_id, due_date, created_at, updated_at)
VALUES(
        'Design Database',
        'Create ER Diagram and Database Schema',
        'OPEN',
        'HIGH',
        3,
        1,
        '2026-07-01',
        NOW(),
        NOW()
      ),
      (
        'Develop User APIs',
        'Create CRUD APIs for User Module',
        'IN_PROGRESS',
        'CRITICAL',
        3,
        1,
        '2026-07-05',
        NOW(),
        NOW()
      ),
      (
        'Swagger Documentation',
        'Document all APIs using OpenAPI',
        'DONE',
        'MEDIUM',
        4,
        '1',
        '2026-06-10',
        NOW(),
        NOW()
      ),
      (
        'Integration Testing',
        'Perform End-to-End Testing',
        'BLOCKED',
        'HIGH',
        4,
        2,
        '2026-06-25',
        NOW(),
        NOW()
      );


-- TASK COMMENTS

INSERT INTO task_comments
(task_id, user_id, comment_text, created_at)
VALUES(
        1,
        3,
        'Database schema creation is in progress.',
        NOW()
      ),
      (
        2,
        4,
        'Need API documentation before testing.',
        NOW()
      ),
      (
        2,
        3,
        'Swagger implementation started.',
        NOW()
      );


-- TASK ACTIVITIES

INSERT INTO task_activities(task_id, activity_type, old_value, new_value, updated_by, activity_timestamp)
VALUES(
        1,
        'CREATED',
        NULL,
        'Task Created',
        3,
        NOW()
      ),
      (
        2,
        'STATUS_CHANGED',
        'OPEN',
        'IN_PROGRESS',
        3,
        NOW()
      ),
      (
        3,
        'COMMENT_ADDED',
        NULL,
        'Need API documentation before testing.',
        4,
        NOW()
      ),
      (
        4,
        'PRIORITY_CHANGED',
        'MEDIUM',
        'HIGH',
        4,
        NOW()
      );