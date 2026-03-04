# Testing and Running the Project

This document provides instructions on how to test and run the Hexagonal Architecture Spring Boot application.

## Running Tests

To run the unit and integration tests (JUnit 5 + MockMvc):
1. Open your terminal in the root of the project.
2. Ensure the `run_tests.sh` script has execution permissions (`chmod +x run_tests.sh`).
3. Execute the script:
   ```bash
   ./run_tests.sh
   ```

*Note: The project now uses WireMock to test external HTTP calls made by `SwapiStarShipClient` in the infrastructure layer. The tests run automatically with `./run_tests.sh`.*

## Running the Application

To run the application locally:
1. Open your terminal in the root of the project.
2. Ensure the `run_project.sh` script has execution permissions (`chmod +x run_project.sh`).
3. Execute the script:
   ```bash
   ./run_project.sh
   ```

## Example API Calls

Once the application is running (by default on port `1977`), you can test the REST endpoints using `curl` or any API client.

### 1. Say Hi Endpoint
```bash
curl -X GET http://localhost:1977/rescue-fleets/hi/Luke
```
**Expected Response:** `Hi Luke`

### 2. Assemble A Fleet
```bash
curl -X POST http://localhost:1977/rescue-fleets \
  -H "Content-Type: application/json" \
  -d '{"numberOfPassengers": 6}'
```
**Expected Response:** `{"id":"[UUID]","starships":[...]}`
