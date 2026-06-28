package com.ecabs.ridemaching.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class Ride {
    private final String rideId;
    private final String riderId;
    private final Driver driver;
    private final Location pickupLocation;
    private volatile RideStatus status;
    private final Instant createdAt;
    private volatile Instant completedAt;

    public Ride(String rideId, String riderId, Driver driver, Location pickupLocation){
        this.rideId = rideId;
        this.riderId = riderId;
        this.driver = driver;
        this.pickupLocation = pickupLocation;
        this.status = RideStatus.ACTIVE;
        this.createdAt = Instant.now();

    }

    public void completed() {
        this.status = RideStatus.COMPLETED;
        this.completedAt = Instant.now();
    }
}
