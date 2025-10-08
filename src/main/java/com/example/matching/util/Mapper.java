package com.example.matching.util;

import com.example.matching.driver.Driver;
import com.example.matching.driver.DriverModel;
import com.example.matching.ride.Ride;
import com.example.matching.ride.RideModel;
import org.springframework.data.geo.Point;

public class Mapper {

	public static Driver driverModelEntity(DriverModel model) {
		if (model == null) {
			return null;
		}
		Driver entity = new Driver();
		entity.setName(model.getName());
		entity.setAvailable(model.isAvailable());
		entity.setLocation(new Point(model.getLocationX(), model.getLocationY()));
		return entity;
	}

	public static DriverModel driverEntityToModel(Driver entity) {
		if (entity == null) {
			return null;
		}
		DriverModel model = new DriverModel();
		model.setName(entity.getName());
		model.setAvailable(entity.isAvailable());
		if (entity.getLocation() != null) {
			model.setLocationX(entity.getLocation().getX());
			model.setLocationY(entity.getLocation().getY());
		}
		return model;
	}

	public static RideModel rideEntityToModel(Ride entity) {
		if (entity == null) {
			return null;
		}

		RideModel model = new RideModel();
		model.setRideID(entity.getId().toString());
		if (entity.getPickupLocation() != null) {
			model.setPickupLocationX(entity.getPickupLocation().getX());
			model.setPickupLocationY(entity.getPickupLocation().getY());
		}
		model.setDriver(entity.getNearestDriver());
		model.setCompleted(entity.isCompleted());
		return model;
	}

	public static Ride rideModelToEntity(RideModel model) {
		if (model == null) {
			return null;
		}

		Ride entity = new Ride();
		entity.setPickupLocation(new Point(model.getPickupLocationX(), model.getPickupLocationY()));
		entity.setNearestDriver(model.getDriver());
		entity.setCompleted(model.isCompleted());
		return entity;
	}
}
