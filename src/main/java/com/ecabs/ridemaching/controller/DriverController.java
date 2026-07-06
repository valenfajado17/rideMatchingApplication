package com.ecabs.ridemaching.controller;

import com.ecabs.ridemaching.dto.Dtos.*;
import com.ecabs.ridemaching.model.Driver;
import com.ecabs.ridemaching.model.Location;
import com.ecabs.ridemaching.service.DriverService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/driver")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    /**
     * Register a new driver or updated an existing ine
     */
    @PostMapping
    public ResponseEntity<DriverResponse> registerDriver(@RequestBody DriverRequest request) {
        DriverResponse response = driverService.registerOrUpdateDriver(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Driver>> getDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @GetMapping("/{driverId}")
    public ResponseEntity<Driver> getDriverById(@PathVariable String driverId) {
        return ResponseEntity.ok(driverService.getDriverById(driverId));
    }

    @PatchMapping("/{driverId}/location")
    public ResponseEntity<DriverResponse> updateLocation(@PathVariable String driverId, @RequestBody UpdateDriverLocationRequest location) {
        DriverResponse response = driverService.updateLocation(driverId, location);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/nearby")
    public ResponseEntity<List<NearbyDriverResponse>> getDriversNearby(@RequestBody NearbyDriverRequest request) {
        Location location = new Location(request.location().x(), request.location().y());
        List<NearbyDriverResponse> nearbyDrivers = driverService.getNearestDriversAvailable(location, request.count());
        return ResponseEntity.ok(nearbyDrivers);
    }
}
