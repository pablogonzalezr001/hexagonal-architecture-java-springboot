# Project Architecture

This project follows **Hexagonal Architecture** (also known as Ports and Adapters). The main goal is to isolate the core business logic (Domain) from outside concerns such as web frameworks, databases, or external APIs (Infrastructure).

## Mermaid Architecture Diagram

Below is a Mermaid representation showing how the Domain connects to the Infrastructure.

```mermaid
classDiagram
    %% Domain Layer
    namespace Domain {
        class AssembleAFleet {
            <<Interface>>
            +forPassengers(int numberOfPassengers) Fleet
        }
        
        class FleetAssembler {
            <<DomainService>>
            +forPassengers(int numberOfPassengers) Fleet
            -selectStarShips(...) List~StarShip~
        }
        
        class StarShipInventory {
            <<Interface>>
            +starShips() List~StarShip~
        }
        
        class Fleets {
            <<Interface>>
            +getById(UUID id) Fleet
            +save(Fleet fleet) Fleet
        }

        class StarShip {
            +name() String
            +passengersCapacity() int
            +cargoCapacity() BigDecimal
        }

        class Fleet {
            +id() UUID
            +starships() List~StarShip~
        }
    }

    %% Infrastructure Layer
    namespace Infrastructure {
        class RescueFleetController {
            <<RestController>>
            +assembleAFleet(RescueFleetRequest request) ResponseEntity
            +getFleetById(UUID id) ResponseEntity
        }

        class SwapiStarShipClient {
            <<Component>>
            +starShips() List~StarShip~
        }
        
        class InMemoryFleets {
            <<Stub>>
            +getById(UUID id) Fleet
            +save(Fleet fleet) Fleet
        }
    }

    %% Relationships
    AssembleAFleet <|-- FleetAssembler : implements (API Port)
    StarShipInventory <|-- SwapiStarShipClient : implements (SPI Adapter)
    Fleets <|-- InMemoryFleets : implements (SPI Adapter)

    RescueFleetController --> AssembleAFleet : calls
    RescueFleetController --> Fleets : calls
    FleetAssembler --> StarShipInventory : uses
    FleetAssembler --> Fleets : uses
    FleetAssembler --> Fleet : creates/manages
    FleetAssembler --> StarShip : creates/manages
```

### Components Explanation

- **Domain Layer (Core)**
  - `AssembleAFleet`: Inbound (Primary) Port for assembling a rescue fleet.
  - `FleetAssembler`: The Domain Service that implements the business logic use-case.
  - `StarShipInventory` / `Fleets`: Outbound (Secondary) Ports (SPIs) needed by the domain to fetch data or persist state.
  - `StarShip` / `Fleet`: Pure domain records/entities containing business rules.

- **Infrastructure Layer (Adapters)**
  - `RescueFleetController`: Inbound (Primary) Adapter mapped to web endpoints. Uses the `AssembleAFleet` port.
  - `SwapiStarShipClient`: Outbound (Secondary) Adapter that implements `StarShipInventory` to fetch starships via external HTTP API (SWAPI).
  - `InMemoryFleets`: Outbound (Secondary) Stub Adapter representing an in-memory repository implementing `Fleets`.
