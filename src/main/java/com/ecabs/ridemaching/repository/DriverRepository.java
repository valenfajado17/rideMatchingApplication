package com.ecabs.ridemaching.repository;

import com.ecabs.ridemaching.model.Driver;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class DriverRepository {

    private final ConcurrentHashMap<String, Driver> drivers = new ConcurrentHashMap<>();

    public Driver save(Driver driver){
        drivers.put(driver.getDriverId(), driver);
        return driver;
    }

    public Optional<Driver> findById(String id) {
        return Optional.ofNullable(drivers.get(id));
    }

    public Collection<Driver> findAll() {
        return drivers.values();
    }

    public boolean exists(String id){
        return drivers.containsKey(id);
    }

    public int size() {
        return drivers.size();
    }
}
