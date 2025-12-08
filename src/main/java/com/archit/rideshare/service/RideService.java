package com.archit.rideshare.service;

import java.util.Date;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.archit.rideshare.dto.RideReq;
import com.archit.rideshare.exception.BadRequestException;
import com.archit.rideshare.exception.NotFoundException;
import com.archit.rideshare.model.Ride;
import com.archit.rideshare.model.User;
import com.archit.rideshare.repository.RideRepo;
import com.archit.rideshare.repository.UserRepo;

@Service
public class RideService {

    private final RideRepo rideRepo;
    private final UserRepo usrRepo;

    public RideService(RideRepo rideRepo, UserRepo usrRepo) {
        this.rideRepo = rideRepo;
        this.usrRepo = usrRepo;
    }

    private String curUname() {
        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        if (a == null) {
            throw new BadRequestException("no auth");
        }
        return a.getName();
    }

    private User curUser() {
        String uname = curUname();
        return usrRepo.findByUname(uname)
                .orElseThrow(() -> new NotFoundException("user not found"));
    }

    public Ride createRide(RideReq req) {
        User u = curUser();

        Ride r = new Ride();
        r.setUserId(u.getId());
        r.setDriverId(null);
        r.setPickLoc(req.getPickLoc());
        r.setDropLoc(req.getDropLoc());
        r.setSts("REQUESTED");
        r.setCreatedAt(new Date());

        return rideRepo.save(r);
    }

    public List<Ride> userRides() {
        User u = curUser();
        return rideRepo.findByUserId(u.getId());
    }

    public List<Ride> pendingRides() {
        return rideRepo.findBySts("REQUESTED");
    }

    public Ride acceptRide(String rideId) {
        User drv = curUser();

        Ride r = rideRepo.findById(rideId)
                .orElseThrow(() -> new NotFoundException("ride not found"));

        if (!"REQUESTED".equals(r.getSts())) {
            throw new BadRequestException("ride not in requested state");
        }

        r.setDriverId(drv.getId());
        r.setSts("ACCEPTED");

        return rideRepo.save(r);
    }

    public Ride completeRide(String rideId) {
        Ride r = rideRepo.findById(rideId)
                .orElseThrow(() -> new NotFoundException("ride not found"));

        if (!"ACCEPTED".equals(r.getSts())) {
            throw new BadRequestException("ride not in accepted state");
        }

        r.setSts("COMPLETED");

        return rideRepo.save(r);
    }
}
