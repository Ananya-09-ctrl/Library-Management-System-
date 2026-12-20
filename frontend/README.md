# Library Management System – Frontend

Angular frontend for the Library Catalog, Membership and Lending System.

Built using Angular CLI 17.3.17.

## Prerequisites

- Node.js 20+
- npm 10+
- Angular CLI 17+

## Development Server

1. Make sure the Spring Boot backend is running at `http://localhost:8080`.

2. Install dependencies:

   ```bash
   npm install
   ```

3. Start the Angular development server with the proxy:

   ```bash
   ng serve --proxy-config proxy.conf.json
   ```

4. Open the localhost URL displayed in the terminal.

The application automatically reloads when source files are changed.

## Application Modules

- Dashboard
- Books Management
- Members Management
- Book Copies Management
- Loans Management
- Reservations Management

## Backend Integration

The frontend communicates with the Spring Boot REST API using the `/api` endpoint.

Backend base URL: `http://localhost:8080/api`

See the root `API_CONTRACT.md` for API endpoints and JSON field names.

## Build

```bash
ng build
```

Build artifacts are stored in the `dist/` directory.

## Unit Tests

```bash
ng test
```