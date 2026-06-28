package com.ecabs.ridemaching.dto;

public class Dtos {

//  ------------------- Request DTOs --------------

    public record DriverRequest(
            String driverId,
            String name,
            LocationDto location) {}

    public record RideRequest(
            String riderId,
            LocationDto location
    ){}

    public record UpdateDriverLocationRequest(LocationDto location){}

    public record NearbyDriverRequest(LocationDto location, Integer count) {}

    public record LocationDto (double x, double y) {}

//  ------------------- Response DTOs --------------
    public record DriverResponse(
            String driverId,
            String name,
            LocationDto location,
            boolean isAvailable
    ) {}

    public record RideResponse(
            String rideId,
            String riderId,
            DriverResponse driverResponse,
            LocationDto pickuplocation,
            String status,
            String createdAt,
            String completedAt
    ){}

    public record NearbyDriverResponse(
            String driverId,
            String name,
            LocationDto location,
            double distance
    ) {}

    public record ErrorResponse(String error, String message){}
}
