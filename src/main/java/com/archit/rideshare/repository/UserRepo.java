package com.archit.rideshare.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.archit.rideshare.model.User;

public interface UserRepo extends MongoRepository<User, String> {

    Optional<User> findByUname(String uname);

    boolean existsByUname(String uname);
}
