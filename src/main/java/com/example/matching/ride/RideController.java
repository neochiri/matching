package com.example.matching.ride;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/ride")
@Tag(name = "Ride API", description = "Ride API documentation.")
public class RideController {

	private final RideService rideService;

	public RideController(RideService rideService) {
		this.rideService = rideService;
	}

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(summary = "Create a ride", description = "Returns a created ride")
	public ResponseEntity<RideModel> createRide(@RequestBody RideModel rideModel) {
		RideModel ride = rideService.createRide(rideModel);
		return ResponseEntity.ok(ride);
	}

	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(summary = "Update a driver", description = "Returns an updated driver")
	public ResponseEntity<RideModel> updateRide(@RequestBody RideModel rideModel, @PathVariable String id) {
		RideModel ride = rideService.updateRide(rideModel, UUID.fromString(id));
		return ResponseEntity.ok(ride);
	}
}
