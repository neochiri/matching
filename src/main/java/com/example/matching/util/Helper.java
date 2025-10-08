package com.example.matching.util;

import org.springframework.data.geo.Point;

public class Helper {

	private Helper() {
		// Private constructor for util class
	}

	public static double getDistanceBetweenLocations(Point point, double x, double y) {
		double dx = point.getX() - x;
		double dy = point.getY() - y;
		return Math.sqrt(dx * dx + dy * dy);
	}
}
