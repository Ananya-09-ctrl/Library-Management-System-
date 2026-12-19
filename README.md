# Library Catalog, Membership and Lending System

Angular frontend + Spring Boot REST API + MySQL.

## Prerequisites
- Java 17+
- MySQL 8+ (running)
- Node 18.19+ / 20+ and Angular CLI (frontend only)

## Backend setup (Spring Boot, port 8080)

1. Load the schema and sample data (first time only):

        mysql -u root -p -e "DROP DATABASE IF EXISTS library_db;"
        mysql -u root -p < schema.sql

2. Start the API (use your own MySQL root password):

        cd backend
        export DB_PASSWORD='your_mysql_password'
        ./mvnw spring-boot:run

3. Check it works:

        curl localhost:8080/api/dashboard

The database password is read from the DB_PASSWORD environment variable. No secrets are stored in the repo.

## Frontend setup (Angular, port 4200)

    cd frontend
    npm install
    ng serve

Open http://localhost:4200. The API base URL is http://localhost:8080/api (CORS is enabled for port 4200).

## REST API summary
See API_CONTRACT.md for all endpoints and JSON field names.

| Resource | Endpoint |
|---|---|
| Books | /api/books (supports ?q=search) |
| Members | /api/members (supports ?q=search) |
| Book copies | /api/book-copies (supports ?bookId=) |
| Loans | /api/loans, POST /api/loans/issue, POST /api/loans/{id}/return, GET /api/loans/overdue |
| Reservations | /api/reservations, POST /api/reservations/{id}/cancel |
| Dashboard | GET /api/dashboard |

## Business rules
- A copy can be issued only if it is AVAILABLE and the member is ACTIVE (otherwise 409).
- Returning a loan sets the copy to AVAILABLE, or MAINTENANCE if damaged.
- A member cannot hold two ACTIVE reservations for the same book (409).
- Records with history cannot be hard-deleted (409). Use status instead: member INACTIVE, copy MAINTENANCE, reservation CANCELLED.
- Errors are JSON: {"status": 409, "message": "..."}; validation errors also include field-level "errors".

## Database
MySQL InnoDB tables: book, member, book_copy, loan, reservation, with primary keys, foreign keys and unique constraints (isbn, membership_number, email, accession_number, loan_number). See schema.sql.
