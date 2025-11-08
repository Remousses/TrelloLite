CREATE DATABASE trello_lite;

USE trello_lite;

CREATE TABLE users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(150) NOT NULL UNIQUE,
    password_hash NVARCHAR(MAX) NOT NULL,
    role NVARCHAR(50) DEFAULT 'member',
    created_at DATETIME2 DEFAULT GETDATE()
);

CREATE TABLE projects (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(150) NOT NULL,
    description NVARCHAR(MAX),
    status NVARCHAR(50) DEFAULT 'active',
    created_by INT NULL,
    created_at DATETIME2 DEFAULT GETDATE(),
    updated_at DATETIME2 DEFAULT GETDATE(),
    CONSTRAINT fk_projects_users FOREIGN KEY (created_by) REFERENCES users(id)
);

CREATE TABLE project_members (
    user_id INT NOT NULL,
    project_id INT NOT NULL,
    role NVARCHAR(50) DEFAULT 'member',
    joined_at DATETIME2 DEFAULT GETDATE(),
    PRIMARY KEY (user_id, project_id),
    CONSTRAINT fk_pm_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_pm_project FOREIGN KEY (project_id) REFERENCES projects(id)
);

CREATE TABLE tasks (
    id INT IDENTITY(1,1) PRIMARY KEY,
    project_id INT NOT NULL,
    title NVARCHAR(200) NOT NULL,
    description NVARCHAR(MAX),
    status NVARCHAR(50) DEFAULT 'todo',
    priority NVARCHAR(20) DEFAULT 'medium',
    due_date DATE,
    created_by INT NULL,
    assigned_to INT NULL,
    created_at DATETIME2 DEFAULT GETDATE(),
    updated_at DATETIME2 DEFAULT GETDATE(),
    CONSTRAINT fk_tasks_project FOREIGN KEY (project_id) REFERENCES projects(id),
    CONSTRAINT fk_tasks_created_by FOREIGN KEY (created_by) REFERENCES users(id),
    CONSTRAINT fk_tasks_assigned_to FOREIGN KEY (assigned_to) REFERENCES users(id)
);

CREATE TABLE comments (
    id INT IDENTITY(1,1) PRIMARY KEY,
    task_id INT NOT NULL,
    user_id INT NOT NULL,
    content NVARCHAR(MAX) NOT NULL,
    created_at DATETIME2 DEFAULT GETDATE(),
    CONSTRAINT fk_comments_task FOREIGN KEY (task_id) REFERENCES tasks(id),
    CONSTRAINT fk_comments_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE activity_logs (
    id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NULL,
    entity_type NVARCHAR(50),
    entity_id INT,
    action NVARCHAR(100),
    details NVARCHAR(MAX),
    created_at DATETIME2 DEFAULT GETDATE(),
    CONSTRAINT fk_logs_user FOREIGN KEY (user_id) REFERENCES users(id)
);

INSERT INTO users (name, email, password_hash, role) VALUES
('Alice Dupont', 'alice@taskflow.io', 'hashed_pw_1', 'admin'),
('Bruno Martin', 'bruno@taskflow.io', 'hashed_pw_2', 'member'),
('Claire Leroy', 'claire@taskflow.io', 'hashed_pw_3', 'member');

INSERT INTO projects (name, description, status, created_by) VALUES
('Refonte API', 'Réécriture complète de l’API REST en Node.js', 'active', 1),
('Nouvelle Interface', 'Refonte de l’UI principale avec React + Tailwind', 'active', 3);

INSERT INTO project_members (user_id, project_id, role) VALUES
(1, 1, 'owner'),
(2, 1, 'collaborator'),
(3, 2, 'owner'),
(1, 2, 'collaborator');

INSERT INTO tasks (project_id, title, description, status, priority, due_date, created_by, assigned_to) VALUES
(1, 'Configurer la base SQL Server', 'Créer tables et relations.', 'done', 'high', '2025-02-10', 1, 2),
(1, 'Implémenter authentification JWT', 'Tokens + refresh.', 'in_progress', 'high', '2025-02-18', 1, 2),
(2, 'Créer maquettes Figma', 'Préparer les mockups pour la nouvelle UI.', 'in_progress', 'medium', '2025-02-25', 3, 3),
(2, 'Intégrer Tailwind CSS', 'Appliquer les nouveaux styles.', 'todo', 'low', '2025-03-05', 1, 3);

INSERT INTO comments (task_id, user_id, content) VALUES
(1, 2, 'Base créée et testée.'),
(2, 1, 'Attention au refresh token, à revoir.'),
(3, 3, 'Maquettes terminées, prêtes pour validation.');

INSERT INTO activity_logs (user_id, entity_type, entity_id, action, details) VALUES
(1, 'project', 1, 'created', '{"message": "Projet Refonte API créé"}'),
(2, 'task', 2, 'updated', '{"status": "in_progress"}'),
(3, 'task', 3, 'commented', '{"comment_id": 3"}');
