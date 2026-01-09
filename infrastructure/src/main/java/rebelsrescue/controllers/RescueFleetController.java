package rebelsrescue.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rebelsrescue.fleet.api.AssembleAFleet;
import rebelsrescue.fleet.spi.Fleets;
import rebelsrescue.record.FleetResource;
import rebelsrescue.record.RescueFleetRequest;

import java.net.URISyntaxException;
import java.util.UUID;

import static org.springframework.http.ResponseEntity.created;
import static org.springframework.http.ResponseEntity.ok;
import static org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder.fromMethodCall;
import static org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder.on;

@RestController
@RequestMapping("/rescue-fleets")
public class RescueFleetController {
    private final AssembleAFleet assembleAFleet;
    private final Fleets fleets;

    public RescueFleetController(AssembleAFleet assembleAFleet, Fleets fleets) {
        this.assembleAFleet = assembleAFleet;
        this.fleets = fleets;
    }

    @GetMapping("/hi/{id}")
    public ResponseEntity<String> getHi(@PathVariable String id) {
        return ok("Hi " + id);
    }

    @PostMapping
    public ResponseEntity<FleetResource> assembleAFleet(@RequestBody RescueFleetRequest rescueFleetRequest) throws URISyntaxException {
        var fleet = assembleAFleet.forPassengers(rescueFleetRequest.numberOfPassengers);
        return created(fromMethodCall(on(this.getClass()).getFleetById(fleet.id())).build().toUri())
                .body(new FleetResource(fleet));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FleetResource> getFleetById(@PathVariable UUID id) {
        return ok(new FleetResource(fleets.getById(id)));
    }
}
