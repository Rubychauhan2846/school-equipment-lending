# School Equipment Lending - Full Stack Starter (JWT + Tailwind + Tests + Postman)

## How to run backend
1. Open terminal, go to `backend`
2. Run `./gradlew bootRun` (or import into IDE and run `SchoolLendingApplication`)
3. Server runs on http://localhost:8080
4. Swagger UI: http://localhost:8080/swagger-ui.html
5. H2 console: http://localhost:8080/h2-console (JDBC URL as in application.properties)

Default users:
- admin / adminpass (ADMIN)
- student / studpass (STUDENT)
- staff / staffpass (STAFF)

## How to run frontend
1. Node 18+ recommended
2. `cd frontend`
3. `npm install`
4. `npm run dev`
5. Open the Vite dev URL (usually http://localhost:5173)

## Postman
See `postman/School-Equipment-Lending.postman_collection.json` to import.

## Notes
- JWT secret is in `application.properties` for demo only. Replace it in production.
- The JWT filter requires `Authorization: Bearer <token>` for `/api/*` endpoints except `/api/auth/*`.
