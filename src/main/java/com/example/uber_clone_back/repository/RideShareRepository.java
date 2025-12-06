package com.example.uber_clone_back.repository;

import com.example.uber_clone_back.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RideShareRepository extends MongoRepository<Ride,String> {
    List<Ride> findByStatus(String status);

    List<Ride> findByUserId(String userId);
}