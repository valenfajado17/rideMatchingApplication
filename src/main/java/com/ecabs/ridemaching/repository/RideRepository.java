package com.ecabs.ridemaching.repository;

import com.ecabs.ridemaching.model.Ride;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class RideRepository {

    private final ConcurrentHashMap<String,Ride> rides = new ConcurrentHashMap<>();

    public Ride save(Ride ride) {
        rides.put(ride.getRideId(), ride);
        return  ride;
    }

    public Optional<Ride> getById(String id){
        return Optional.ofNullable(rides.get(id));
    }

    public Collection<Ride> findAll(){
        return rides.values();
    }

    public int size(){
        return rides.size();
    }




}
