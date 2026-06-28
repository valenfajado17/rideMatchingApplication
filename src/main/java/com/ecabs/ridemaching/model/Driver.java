package com.ecabs.ridemaching.model;

import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
@Setter
public class Driver {
    private final String driverId;
    private String name;
    private volatile Location location;
    private final AtomicBoolean available;

    public Driver(String driverId, String name, Location location) {
        this.driverId = driverId;
        this.name = name;
        this.location = location;
        this.available = new AtomicBoolean(true);
    }



    public boolean isAvailable() {
        return available.get();
    }

    public boolean markUnavailable(){
        return available.compareAndExchange(true, false);
    }

    public void markAvailable(){
        available.set(true);
    }
}
