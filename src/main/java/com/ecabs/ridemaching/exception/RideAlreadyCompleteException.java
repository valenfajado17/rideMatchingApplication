package com.ecabs.ridemaching.exception;

public class RideAlreadyCompleteException extends RuntimeException{
    public RideAlreadyCompleteException(String rideId){
        super("Ride with id: "+rideId+" has already been completed");
    }
}
