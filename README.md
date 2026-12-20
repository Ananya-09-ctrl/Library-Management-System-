# Library Catalog, Membership and Lending System

An integrated Library Management System built using Angular, Spring Boot REST API and MySQL.

## Prerequisites

- Java 17+
- MySQL 8+
- Node.js 20+
- npm 10+
- Angular CLI 17+

## Backend Setup (Spring Boot)

The backend runs on port 8080.

### 1. Database Setup

Load the schema and sample data into MySQL (first-time setup only):

```bash
mysql -u root -p < schema.sql
```

If the database already exists and contains project data, do not reload the schema unnecessarily.

### 2. Start the Backend

Navigate to the backend folder:

```cmd
cd backend
```

Set your MySQL password in Windows CMD:

```cmd
set DB_PASSWORD=your_mysql_password
```

Start Spring Boot:

```cmd
mvnw.cmd spring-boot:run
```

### 3. Verify Backend

Run:

```cmd
curl.exe http://localhost:8080/api/dashboard
```

The API should return dashboard statistics.

## Frontend Setup (Angular)

### 1. Navigate to Frontend

```cmd
cd frontend
```

### 2. Install Dependencies

```cmd
npm install
```

### 3. Start Angular

```cmd
ng serve --proxy-config proxy.conf.json
```

Open the localhost URL displayed in the terminal.

The frontend communicates with the backend through the `/api` proxy.

## Application Modules

1. Dashboard
2. Books Management
3. Members Management
4. Book Copies Management
5. Loans Management
6. Reservations Management

## REST API Summary

Base URL: `http://localhost:8080/api`

See `API_CONTRACT.md` for complete endpoints and JSON field names.

| Resource | Endpoint |
|---|---|
| Books | /api/books |
| Members | /api/members |
| Book Copies | /api/book-copies |
| Loans | /api/loans |
| Reservations | /api/reservations |
| Dashboard | /api/dashboard |

## Business Rules

- A copy can be issued only if it is AVAILABLE and the member is ACTIVE.
- Returning a loan sets the copy to AVAILABLE or MAINTENANCE if damaged.
- A member cannot hold two ACTIVE reservations for the same book.
- Records with history cannot be hard-deleted.
- Members can be marked INACTIVE.
- Copies can be marked MAINTENANCE.
- Reservations can be CANCELLED.
- Errors are returned in JSON format.

## Database

MySQL InnoDB tables:

- book
- member
- book_copy
- loan
- reservation

The database uses primary keys, foreign keys and unique constraints.

See `schema.sql` for the database structure and sample data.