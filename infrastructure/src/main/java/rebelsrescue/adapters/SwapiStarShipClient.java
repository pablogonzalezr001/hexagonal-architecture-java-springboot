package rebelsrescue.adapters;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import rebelsrescue.fleet.record.StarShip;
import rebelsrescue.fleet.spi.StarShipInventory;

import org.springframework.context.annotation.Primary;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
@Primary
public class SwapiStarShipClient implements StarShipInventory {

    private final RestTemplate restTemplate;
    private final String swapiUrl;

    public SwapiStarShipClient(RestTemplate restTemplate,
            @Value("${swapi.url:https://swapi.dev/api}") String swapiUrl) {
        this.restTemplate = restTemplate;
        this.swapiUrl = swapiUrl;
    }

    @Override
    public List<StarShip> starShips() {
        try {
            SwapiResponse response = restTemplate.getForObject(swapiUrl + "/starships", SwapiResponse.class);
            if (response != null && response.results != null) {
                return response.results.stream().map(dto -> new StarShip(
                        dto.name,
                        parsePassengers(dto.passengers),
                        parseCargo(dto.cargo_capacity))).toList();
            }
        } catch (Exception e) {
            // Log or handle error, returning empty list or a fallback
            System.err.println("Error fetching starships: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    private int parsePassengers(String val) {
        if (val == null || "n/a".equalsIgnoreCase(val) || "unknown".equalsIgnoreCase(val))
            return 0;
        try {
            return Integer.parseInt(val.replace(",", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private BigDecimal parseCargo(String val) {
        if (val == null || "n/a".equalsIgnoreCase(val) || "unknown".equalsIgnoreCase(val))
            return BigDecimal.ZERO;
        try {
            return new BigDecimal(val.replace(",", ""));
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    public record SwapiResponse(List<SwapiStarShipDto> results) {
    }

    public record SwapiStarShipDto(String name, String passengers, String cargo_capacity) {
    }
}
