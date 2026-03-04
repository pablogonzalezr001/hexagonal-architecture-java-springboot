package rebelsrescue.adapters;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;
import rebelsrescue.fleet.record.StarShip;

import java.math.BigDecimal;
import java.util.List;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;

public class SwapiStarShipClientTest {

    private static WireMockServer wireMockServer;

    @BeforeAll
    static void setUp() {
        wireMockServer = new WireMockServer(8089);
        wireMockServer.start();
    }

    @AfterAll
    static void tearDown() {
        wireMockServer.stop();
    }

    @Test
    void shouldFetchStarShips() {
        // Arrange
        String responseBody = """
                    {
                        "results": [
                            {
                                "name": "Millennium Falcon",
                                "passengers": "6",
                                "cargo_capacity": "100000"
                            },
                            {
                                "name": "X-Wing",
                                "passengers": "0",
                                "cargo_capacity": "110"
                            }
                        ]
                    }
                """;

        wireMockServer.stubFor(get(urlEqualTo("/api/starships"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody(responseBody)));

        RestTemplate restTemplate = new RestTemplate();
        SwapiStarShipClient client = new SwapiStarShipClient(restTemplate, "http://localhost:8089/api");

        // Act
        List<StarShip> starShips = client.starShips();

        // Assert
        assertThat(starShips).hasSize(2);
        assertThat(starShips.get(0).name()).isEqualTo("Millennium Falcon");
        assertThat(starShips.get(0).passengersCapacity()).isEqualTo(6);
        assertThat(starShips.get(0).cargoCapacity()).isEqualTo(new BigDecimal("100000"));

        assertThat(starShips.get(1).name()).isEqualTo("X-Wing");
        assertThat(starShips.get(1).passengersCapacity()).isEqualTo(0);
        assertThat(starShips.get(1).cargoCapacity()).isEqualTo(new BigDecimal("110"));
    }
}
