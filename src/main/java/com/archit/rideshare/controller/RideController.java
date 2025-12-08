package com.archit.rideshare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.archit.rideshare.dto.RideReq;
import com.archit.rideshare.model.Ride;
import com.archit.rideshare.service.RideService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideSvc;

    public RideController(RideService rideSvc) {
        this.rideSvc = rideSvc;
    }

    @PostMapping("/rides")
    public ResponseEntity<Ride> create(@Valid @RequestBody RideReq req) {
        return ResponseEntity.ok(rideSvc.createRide(req));
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<Ride>> myRides() {
        return ResponseEntity.ok(rideSvc.userRides());
    }

    @GetMapping("/driver/rides/requests")
    public ResponseEntity<List<Ride>> pending() {
        return ResponseEntity.ok(rideSvc.pendingRides());
    }

    @PostMapping("/driver/rides/{rideId}/accept")
    public ResponseEntity<Ride> accept(@PathVariable String rideId) {
        return ResponseEntity.ok(rideSvc.acceptRide(rideId));
    }

    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<Ride> complete(@PathVariable String rideId) {
        return ResponseEntity.ok(rideSvc.completeRide(rideId));
    }
}
