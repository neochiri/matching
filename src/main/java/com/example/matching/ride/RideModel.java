package com.example.matching.ride;

import lombok.Data;

@Data
public class RideModel {

	private String rideID;
	private double pickupLocationX;
	private double pickupLocationY;
	private boolean completed;
	private String driver;
}
