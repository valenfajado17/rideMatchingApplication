package com.ecabs.ridemaching.exception;

public class RideNotFoundException extends RuntimeException{
    public RideNotFoundException(String driverId){
        super("Ride with id: "+driverId+" not found");
    }
}
