package com.archit.rideshare.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.archit.rideshare.model.Ride;

public interface RideRepo extends MongoRepository<Ride, String> {

    List<Ride> findByUserId(String userId);

    List<Ride> findBySts(String sts);

    List<Ride> findByStsAndDriverId(String sts, String driverId);

    List<Ride> findByDriverId(String driverId);

    long countByUserId(String userId);

    long countByUserIdAndSts(String userId, String sts);

    long countByDriverId(String driverId);

    long countByDriverIdAndSts(String driverId, String sts);
}
