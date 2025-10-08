package com.example.matching.ride;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID;
import lombok.Data;
import org.springframework.data.geo.Point;

@Data
@Entity(name = "ride")
public class Ride {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(name = "pickup_location")
	private Point pickupLocation;

	@Column(name = "completed")
	private boolean completed;

	@Column(name = "nearest_driver")
	private String nearestDriver;
}
