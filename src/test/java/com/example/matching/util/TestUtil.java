package com.example.matching.util;

import com.example.matching.driver.Driver;
import com.example.matching.ride.Ride;
import com.example.matching.ride.RideModel;
import java.util.UUID;
import org.springframework.data.geo.Point;

public class TestUtil {
	public static Driver createDriver() {
		Driver driver = new Driver();
		driver.setId(UUID.randomUUID());
		driver.setName("test");
		driver.setAvailable(false);
		driver.setLocation(new Point(1.0, 1.0));
		return driver;
	}

	public static Ride createRide() {
		Ride ride = new Ride();
		ride.setId(UUID.randomUUID());
		ride.setCompleted(false);
		ride.setNearestDriver("test");
		ride.setPickupLocation(new Point(1.0, 1.0));
		return ride;
	}

	public static RideModel createRideModel() {
		RideModel rideModel = new RideModel();
		rideModel.setCompleted(false);
		rideModel.setPickupLocationX(1.0);
		rideModel.setPickupLocationY(1.0);

		return rideModel;
	}
}
