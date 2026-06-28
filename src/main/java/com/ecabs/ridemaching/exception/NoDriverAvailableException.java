package com.ecabs.ridemaching.exception;

public class NoDriverAvailableException extends RuntimeException{
    public NoDriverAvailableException(){
        super("No available driver found near pickup location");
    }
}
