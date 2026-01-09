package rebelsrescue.fleet.record;

import java.util.List;
import java.util.UUID;

public record Fleet (UUID id, List<StarShip> starships){
    public Fleet(List<StarShip> starships) {
        this(UUID.randomUUID(),starships);
    }
}