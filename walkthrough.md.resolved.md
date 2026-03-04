# Execution and Verification Walkthrough

This document outlines the testing of the newly added features and scripts for the Hexagonal Architecture Spring Boot application.

## 1. Unit testing with Wiremock

To demonstrate that the domain properly interfaces with secondary adapters and to fulfill the requirement for using Wiremock, the following was added:
*   An actual HTTP client adapter [SwapiStarShipClient](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/infrastructure/src/main/java/rebelsrescue/adapters/SwapiStarShipClient.java#15-71) in the `infrastructure` module that fetches starships from SWAPI.
*   A JUnit test class [SwapiStarShipClientTest](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/infrastructure/src/test/java/rebelsrescue/adapters/SwapiStarShipClientTest.java#16-73) that uses a `WireMockServer` to mock the HTTP interaction.
*   Updated [DomainConfiguration](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/infrastructure/src/main/java/rebelsrescue/configuration/DomainConfiguration.java#19-58) to use `@Primary` on the API client to ensure there are no configuration conflicts natively.

Running [./run_tests.sh](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/run_tests.sh) successfully executes `gradlew test` which compiles both modules, executing Domain tests as well as the newly added Wiremock tests:

```bash
BUILD SUCCESSFUL in 4s
14 actionable tasks: 6 executed, 8 up-to-date
```

## 2. Shell Scripts

Both provided scripts were verified:
- [./run_project.sh](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/run_project.sh): Validated to start the Spring Boot Application via `./gradlew :infrastructure:bootRun`.
- [./run_tests.sh](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/run_tests.sh): Validated to run `./gradlew test` across the domain and infrastructure layers.

## 3. Application Verification

Starting the project manually allows us to interact with the API correctly using the newly implemented live API integration:
```bash
curl -X POST http://localhost:1977/rescue-fleets \
  -H "Content-Type: application/json" \
  -d '{"numberOfPassengers": 6}'
```

**Returns successfully:**
```json
{"id":"9df7666c-2c03-465f-9027-0c61036eb043","starships":[{"name":"Millennium Falcon","capacity":6,"passengersCapacity":6,"deprecations":{"capacity":"passengersCapacity"}}]}
```

## 4. Documentation

Documentation has been extensively updated:
-   [TESTING.md](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/TESTING.md): Provides explicit instructions on how to run tests and make HTTP checks on the endpoints.
-   [ARCHITECTURE.md](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/ARCHITECTURE.md): Contains a Mermaid diagram clearly mapping the domain [ports](file:///Users/pablogonzalezramirez/workspace/hexagonal-architecture-java-springboot/build/reports) (primary and secondary) with the corresponding `adapters` in the infrastructure layer.
