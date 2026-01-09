package rebelsrescue.record;

import rebelsrescue.fleet.record.StarShip;

import java.util.Map;

public record StarShipResource(String name, int capacity, int passengersCapacity, Map<String, String> deprecations) {
    public StarShipResource(StarShip starShip) {
        this(
                starShip.name(),
                starShip.passengersCapacity(),
                starShip.passengersCapacity(),
                Map.of("capacity", "passengersCapacity"));
    }
}
