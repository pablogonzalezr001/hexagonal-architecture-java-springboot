package rebelsrescue.configuration;

import ddd.DomainService;
import ddd.Stub;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import rebelsrescue.fleet.FleetAssembler;
import rebelsrescue.fleet.api.AssembleAFleet;
import rebelsrescue.fleet.record.Fleet;
import rebelsrescue.fleet.record.StarShip;
import rebelsrescue.fleet.spi.Fleets;
import rebelsrescue.fleet.spi.StarShipInventory;
import rebelsrescue.fleet.spi.stubs.StarShipInventoryStub;

import java.util.List;

@Configuration
@ComponentScan(basePackageClasses = { FleetAssembler.class }, includeFilters = {
        @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = { DomainService.class,
                Stub.class }) }, excludeFilters = {
                        @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = {
                                StarShipInventoryStub.class }) })
public class DomainConfiguration {

    /*
     * @Bean
     * Fleets fleets() {
     * return new Fleets() {
     * 
     * @Override
     * public Fleet getById(java.util.UUID id) {
     * throw new UnsupportedOperationException("Not implemented in this stub");
     * }
     * 
     * @Override
     * public Fleet save(Fleet fleet) {
     * return fleet;
     * }
     * };
     * }
     * 
     * @Bean
     * StarShipInventory starShipInventory() {
     * return List::of;
     * }
     * 
     * @Bean
     * AssembleAFleet assembleAFleet(
     * StarShipInventory inventory,
     * Fleets fleets
     * ) {
     * return new FleetAssembler(inventory, fleets);
     * }
     */
}
