package com.ecabs.ridemaching.service;

import com.ecabs.ridemaching.dto.Dtos.*;
import com.ecabs.ridemaching.exception.DriverNotFoundException;
import com.ecabs.ridemaching.exception.NoDriverAvailableException;
import com.ecabs.ridemaching.model.Driver;
import com.ecabs.ridemaching.model.Location;
import com.ecabs.ridemaching.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public DriverResponse registerOrUpdateDriver(DriverRequest request) {
        Location location = new Location(request.location().x(), request.location().y());

        if (driverRepository.exists(request.driverId())) {
            Driver driver = getDriverById(request.driverId());
            driver.setLocation(location);
            driver.setName(request.name());
            return toResponse(driver);
        }
        Driver driver = new Driver(request.driverId(), request.name(), location);
        driverRepository.save(driver);
        return toResponse(driver);
    }

    public List<Driver> getAllDrivers(){
        return driverRepository.findAll().stream().toList();
    }

    public Driver getDriverById(String driverId) {
        return driverRepository.findById(driverId).orElseThrow(() -> new DriverNotFoundException(driverId));
    }

    public DriverResponse updateLocation(String driverId, UpdateDriverLocationRequest request) {
        Driver driver = getDriverById(driverId);
        driver.setLocation(new Location(request.location().x(), request.location().y()));
        return toResponse(driver);
    }

    public List<NearbyDriverResponse> getNearestDriversAvailable(Location pickup) {
        List<NearbyDriverResponse> driverAvailable = driverRepository.findAll().stream()
                .filter(Driver::isAvailable)
                .map(d -> new NearbyDriverEntry(d, d.getLocation().distanceTo(pickup)))
                .sorted(Comparator.comparingDouble(NearbyDriverEntry::distance))
                .map(e-> new NearbyDriverResponse(
                        e.driver.getDriverId(),
                        e.driver().getName(),
                        new LocationDto(e.driver.getLocation().getX(), e.driver.getLocation().getY()),
                        e.distance()
                ))
                .toList();
        return driverAvailable;
    }

    public Driver findNearbyDriver(Location pickup) {
       return driverRepository.findAll().stream()
            .filter(Driver::isAvailable)
            .sorted(Comparator.comparingDouble(d-> d.getLocation().distanceTo(pickup)))
            .findFirst().orElseThrow(NoDriverAvailableException::new);
    }

    public DriverResponse toResponse(Driver driver) {
        return new DriverResponse(
                driver.getDriverId(),
                driver.getName(),
                new LocationDto(driver.getLocation().getX(), driver.getLocation().getY()),
                driver.isAvailable()
        );
    }

    public record NearbyDriverEntry(Driver driver, double distance) {}
}
