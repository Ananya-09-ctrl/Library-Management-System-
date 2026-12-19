# API Contract (base URL: http://localhost:8080/api)

## Endpoints
| Method | URL | Purpose |
|---|---|---|
| GET/POST | /books | list / create |
| GET/PUT/DELETE | /books/{id} | get / update / delete |
| GET/POST | /members | list / create |
| GET/PUT/DELETE | /members/{id} | get / update / delete |
| GET/POST | /book-copies | list / create |
| GET/PUT/DELETE | /book-copies/{id} | get / update / delete |
| GET/POST | /loans | list / create |
| GET/PUT/DELETE | /loans/{id} | get / update / delete |
| GET/POST | /reservations | list / create |
| GET/PUT/DELETE | /reservations/{id} | get / update / delete |
| POST | /loans/issue | issue a copy to a member |
| POST | /loans/{id}/return | return a loan |
| GET | /loans/overdue | list overdue loans |
| GET | /dashboard | summary counts |

## JSON field names (camelCase, same as the spec)
Book: bookId, isbn, title, authorName, publisher, category, publicationYear
Member: memberId, membershipNumber, fullName, email, phone, joinDate, memberStatus
BookCopy: copyId, bookId, accessionNumber, shelfLocation, copyStatus, conditionNotes
Loan: loanId, loanNumber, copyId, memberId, issueDate, dueDate, returnDate, loanStatus
Reservation: reservationId, bookId, memberId, reservationDate, expiryDate, reservationStatus

## Allowed status values (fixed, UPPERCASE)
memberStatus: ACTIVE, INACTIVE
copyStatus: AVAILABLE, ISSUED, MAINTENANCE
loanStatus: ISSUED, RETURNED
reservationStatus: ACTIVE, CANCELLED, FULFILLED, EXPIRED

## Formats
Dates: "2026-12-19" (YYYY-MM-DD)
POST /loans/issue body: { "copyId": 1, "memberId": 1 }
POST /loans/{id}/return body: { "damaged": false }
GET /dashboard response: { "availableCopies": 0, "activeLoans": 0, "overdueCount": 0 }
Errors: { "status": 409, "message": "Copy is not available" }