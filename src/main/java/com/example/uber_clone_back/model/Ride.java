package com.example.uber_clone_back.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "rides")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ride {

    @Id
    private String id;

    private String userId;      // Passenger
    private String driverId;    // Driver (nullable)

    private String pickupLocation;
    private String dropLocation;

    // REQUESTED / ACCEPTED / COMPLETED
    private String status;

    private Date createdAt;
}