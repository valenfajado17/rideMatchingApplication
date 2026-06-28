package com.ecabs.ridemaching.service;

import com.ecabs.ridemaching.dto.Dtos.*;
import com.ecabs.ridemaching.exception.NoDriverAvailableException;
import com.ecabs.ridemaching.exception.RideAlreadyCompleteException;
import com.ecabs.ridemaching.exception.RideNotFoundException;
import com.ecabs.ridemaching.repository.DriverRepository;
import com.ecabs.ridemaching.repository.RideRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class RideServiceTest {

    private DriverService driverService;
    private RideService rideService;

    @BeforeEach
    void setup() {
        DriverRepository driverRepository = new DriverRepository();
        RideRepository rideRepository = new RideRepository();

        driverService = new DriverService(driverRepository);
        rideService = new RideService(rideRepository, driverService);

        driverService.registerOrUpdateDriver(new DriverRequest("D1","Luke",new LocationDto(0.0,0.0)));
        driverService.registerOrUpdateDriver(new DriverRequest("D2","John",new LocationDto(10.0,10.0)));
    }

    @Test
    void shouldAssignNearerDriver() {
        RideRequest request = new RideRequest("R1", new LocationDto(1.0,3.2));

        RideResponse response = rideService.requestRide(request);

        assertThat(response.driverResponse().driverId()).isEqualTo("D1");
    }

    @Test
    void assignedDriverShouldBecomeUnavailable() {
        RideRequest request = new RideRequest("R1", new LocationDto(1,1));

        RideResponse response = rideService.requestRide(request);
        assertThat(response.driverResponse().isAvailable()).isFalse();
    }

    @Test
    void completedRideShouldMakeDriverAvailableAgain() {
        RideRequest request = new RideRequest("R1", new LocationDto(1,1));
        RideResponse ride = rideService.requestRide(request);
        rideService.completeRide(ride.rideId());

        assertThat(driverService.getDriverById("D1").isAvailable()).isTrue();
    }

    @Test
    void completedRideShouldHaveCompletedStatus() {
        RideResponse ride = rideService.requestRide(new RideRequest("R1", new LocationDto(1,1)));

        RideResponse completed = rideService.completeRide(ride.rideId());

        assertThat(completed.status()).isEqualTo("COMPLETED");
        assertThat(completed.completedAt()).isNotNull();
    }

    @Test
    void completingRideTwiceShouldThrowException() {
        RideResponse ride = rideService.requestRide(new RideRequest("R1", new LocationDto(1,1)));

        rideService.completeRide(ride.rideId());
        assertThatThrownBy(() -> rideService.completeRide(ride.rideId())).isInstanceOf(RideAlreadyCompleteException.class);
    }

    @Test
    void shouldThrowWhenNoDriversAvailable() {
        rideService.requestRide(new RideRequest("R1", new LocationDto(1,1)));

        rideService.requestRide(new RideRequest("R2", new LocationDto(9,9)));

        assertThatThrownBy(() -> rideService.requestRide(new RideRequest("R3", new LocationDto(5,5))))
            .isInstanceOf(NoDriverAvailableException.class);
    }

    @Test
    void shouldThrowWhenRideDoesNotExist() {
        assertThatThrownBy(() -> rideService.completeRide("UNKNOWN"))
            .isInstanceOf(RideNotFoundException.class);
    }



}

