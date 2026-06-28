package com.ecabs.ridemaching.controller;

import com.ecabs.ridemaching.dto.Dtos.*;
import com.ecabs.ridemaching.model.Ride;
import com.ecabs.ridemaching.service.RideService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService){
        this.rideService = rideService;
    }

    @PostMapping
    public ResponseEntity<RideResponse> requestRide(@RequestBody RideRequest request){
        RideResponse response = rideService.requestRide(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Ride>> getAllRides(){
        return ResponseEntity.ok(rideService.getAllRides());
    }

    @GetMapping("/{rideId}")
    public ResponseEntity<RideResponse> getRideById(@PathVariable String rideId){
        return ResponseEntity.ok(rideService.getRideById(rideId));
    }

    @PostMapping("/{rideId}/completed")
    public ResponseEntity<RideResponse> completeRide(@PathVariable String rideId){
        RideResponse response = rideService.completeRide(rideId);
        return ResponseEntity.ok(response);
    }
}
