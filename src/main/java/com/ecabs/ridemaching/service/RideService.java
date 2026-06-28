package com.ecabs.ridemaching.service;

import com.ecabs.ridemaching.dto.Dtos.*;
import com.ecabs.ridemaching.exception.RideAlreadyCompleteException;
import com.ecabs.ridemaching.exception.RideNotFoundException;
import com.ecabs.ridemaching.model.Driver;
import com.ecabs.ridemaching.model.Location;
import com.ecabs.ridemaching.model.Ride;
import com.ecabs.ridemaching.model.RideStatus;
import com.ecabs.ridemaching.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final DriverService driverService;

    public RideService(RideRepository rideRepository, DriverService driverService) {
        this.rideRepository = rideRepository;
        this.driverService = driverService;
    }

    public RideResponse requestRide(RideRequest request){
        Location pickup = new Location(request.location().x(), request.location().y());

        Driver driver = driverService.findNearbyDriver(pickup);
        driver.markUnavailable();
        String rideId = UUID.randomUUID().toString();
        Ride ride = new Ride(rideId, request.riderId(), driver, pickup);
        rideRepository.save(ride);

        return toResponse(ride);
    }

    public List<Ride> getAllRides(){
        return rideRepository.findAll().stream().toList();
    }
    public RideResponse getRideById(String rideId){
        Ride ride = rideRepository.getById(rideId).orElseThrow(() -> new RideNotFoundException(rideId));
        return toResponse(ride);
    }


    public RideResponse completeRide(String rideId){
        Ride ride = rideRepository.getById(rideId).orElseThrow(() -> new RideNotFoundException(rideId));

        synchronized (ride){
            if (ride.getStatus() == RideStatus.COMPLETED) throw new RideAlreadyCompleteException(rideId);
            ride.completed();
        }
        ride.getDriver().markAvailable();
        return toResponse(ride);
    }


    public RideResponse toResponse(Ride ride) {
        Driver driver = ride.getDriver();
        DriverResponse driverResponse = new DriverResponse(
                driver.getDriverId(),
                driver.getName(),
                new LocationDto(driver.getLocation().getX(), driver.getLocation().getY()),
                driver.isAvailable()
        );
        return new RideResponse(
                ride.getRideId(),
                ride.getRiderId(),
                driverResponse,
                new LocationDto(ride.getPickupLocation().getX(), ride.getPickupLocation().getY()),
                ride.getStatus().name(),
                ride.getCreatedAt().toString(),
                ride.getCompletedAt() != null ? ride.getCompletedAt().toString() : null
        );
    }

}
