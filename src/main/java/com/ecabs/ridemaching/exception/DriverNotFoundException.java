package com.ecabs.ridemaching.exception;

public class DriverNotFoundException extends RuntimeException{
    public DriverNotFoundException(String driverId){
        super("Driver with id: "+driverId+" not found");
    }
}
