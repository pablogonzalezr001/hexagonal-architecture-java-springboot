package rebelsrescue.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import rebelsrescue.fleet.api.AssembleAFleet;
import rebelsrescue.fleet.record.Fleet;
import rebelsrescue.fleet.record.StarShip;
import rebelsrescue.fleet.spi.Fleets;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class RescueFleetControllerTest {

    private MockMvc mockMvc;
    private AssembleAFleet assembleAFleet;
    private Fleets fleets;

    @BeforeEach
    void setUp() {
        assembleAFleet = mock(AssembleAFleet.class);
        fleets = mock(Fleets.class);
        RescueFleetController controller = new RescueFleetController(assembleAFleet, fleets);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldReturnHi() throws Exception {
        mockMvc.perform(get("/rescue-fleets/hi/Luke"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hi Luke"));
    }

    @Test
    void shouldAssembleFleet() throws Exception {
        // Arrange
        UUID fleetId = UUID.randomUUID();
        Fleet fleet = new Fleet(fleetId, List.of(new StarShip("Millennium Falcon", 6, new BigDecimal("100000"))));
        when(assembleAFleet.forPassengers(anyInt())).thenReturn(fleet);

        // Act & Assert
        mockMvc.perform(post("/rescue-fleets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"numberOfPassengers\": 6}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(fleetId.toString()))
                .andExpect(jsonPath("$.starships[0].name").value("Millennium Falcon"));
    }

    @Test
    void shouldGetFleetById() throws Exception {
        // Arrange
        UUID fleetId = UUID.randomUUID();
        Fleet fleet = new Fleet(fleetId, List.of(new StarShip("X-Wing", 1, new BigDecimal("110"))));
        when(fleets.getById(fleetId)).thenReturn(fleet);

        // Act & Assert
        mockMvc.perform(get("/rescue-fleets/" + fleetId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(fleetId.toString()))
                .andExpect(jsonPath("$.starships[0].name").value("X-Wing"));
    }
}
