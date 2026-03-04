package rebelsrescue.fleet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rebelsrescue.fleet.record.Fleet;
import rebelsrescue.fleet.record.StarShip;
import rebelsrescue.fleet.spi.Fleets;
import rebelsrescue.fleet.spi.StarShipInventory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FleetAssemblerTest {

    private FleetAssembler assembler;
    private MockStarShipInventory inventory;
    private MockFleets fleets;

    @BeforeEach
    void setUp() {
        inventory = new MockStarShipInventory();
        fleets = new MockFleets();
        assembler = new FleetAssembler(inventory, fleets);
    }

    @Test
    void shouldAssembleFleetForPassengers_whenThereAreEnoughShips() {
        // Arrange
        inventory.add(new StarShip("Small Ship", 10, new BigDecimal("200000")));
        inventory.add(new StarShip("Big Ship", 50, new BigDecimal("500000")));

        // Act
        Fleet fleet = assembler.forPassengers(60);

        // Assert
        assertThat(fleet.starships()).hasSize(2);
        assertThat(fleet.starships())
                .extracting(StarShip::name)
                .containsExactlyInAnyOrder("Small Ship", "Big Ship");
        assertThat(fleets.savedFleets).hasSize(1);
    }

    @Test
    void shouldIgnoreShipsWithNotEnoughCargoCapacity() {
        // Arrange
        inventory.add(new StarShip("Tiny Cargo Ship", 100, new BigDecimal("10000"))); // below 100000 limit
        inventory.add(new StarShip("Valid Ship", 50, new BigDecimal("150000"))); // above limit

        // Act
        Fleet fleet = assembler.forPassengers(50);

        // Assert
        assertThat(fleet.starships()).hasSize(1);
        assertThat(fleet.starships().getFirst().name()).isEqualTo("Valid Ship");
    }

    @Test
    void shouldPrioritizeShipsWithFewerPassengers() {
        // Arrange
        inventory.add(new StarShip("Large Ship", 100, new BigDecimal("500000")));
        inventory.add(new StarShip("Medium Ship", 50, new BigDecimal("500000")));
        inventory.add(new StarShip("Small Ship", 10, new BigDecimal("500000")));

        // Act - need 60 passengers. Should pick Small (10) and then Medium (50)
        Fleet fleet = assembler.forPassengers(60);

        // Assert
        assertThat(fleet.starships()).hasSize(2);
        assertThat(fleet.starships())
                .extracting(StarShip::name)
                .containsExactly("Small Ship", "Medium Ship");
    }

    private static class MockStarShipInventory implements StarShipInventory {
        private final List<StarShip> ships = new ArrayList<>();

        void add(StarShip ship) {
            ships.add(ship);
        }

        @Override
        public List<StarShip> starShips() {
            return new ArrayList<>(ships);
        }
    }

    private static class MockFleets implements Fleets {
        final List<Fleet> savedFleets = new ArrayList<>();

        @Override
        public Fleet save(Fleet fleet) {
            savedFleets.add(fleet);
            return fleet;
        }

        @Override
        public Fleet getById(java.util.UUID id) {
            return null;
        }
    }
}
