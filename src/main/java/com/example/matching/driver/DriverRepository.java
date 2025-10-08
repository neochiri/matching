package com.example.matching.driver;

import java.util.List;
import java.util.UUID;
import org.springframework.data.geo.Point;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, UUID> {

	Driver findByName(String name);
	List<Driver> findDriverByAvailable(boolean available);
	List<Driver> findDriversByLocationOrderByLocationAsc(Point location);
}
