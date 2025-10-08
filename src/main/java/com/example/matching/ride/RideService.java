package com.example.matching.ride;

import static com.example.matching.util.Helper.getDistanceBetweenLocations;

import com.example.matching.driver.Driver;
import com.example.matching.driver.DriverRepository;
import com.example.matching.exception.MatchingException;
import com.example.matching.util.Mapper;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class RideService {

	private final RideRepository rideRepository;
	private final DriverRepository driverRepository;

	public RideService(RideRepository rideRepository, DriverRepository driverRepository) {
		this.rideRepository = rideRepository;
		this.driverRepository = driverRepository;
	}

	public RideModel createRide(RideModel rideModel) {
		List<Driver> availableDrivers = driverRepository.findDriverByAvailable(true);

		Driver closestDriver = getClosestDriver(rideModel.getPickupLocationX(), rideModel.getPickupLocationY(), availableDrivers);

		if (closestDriver == null) {
			throw new MatchingException("Driver not found");
		}

		rideModel.setCompleted(false);
		rideModel.setDriver(closestDriver.getName());
		Ride ride = rideRepository.save(Mapper.rideModelToEntity(rideModel));

		closestDriver.setAvailable(false);
		driverRepository.save(closestDriver);

		return Mapper.rideEntityToModel(ride);
	}

	public RideModel updateRide(RideModel rideModel, UUID rideID) {
		Optional<Ride> ride = rideRepository.findById(rideID);

		if (ride.isEmpty()) {
			throw new MatchingException("Ride not found");
		}
		Ride rideFound = ride.get();
		rideFound.setCompleted(true);
		Driver driver = driverRepository.findByName(rideModel.getDriver());

		if (driver == null) {
			throw new MatchingException("Driver not found");
		}

		rideFound = rideRepository.save(rideFound);
		driver.setAvailable(true);
		driverRepository.save(driver);

		return Mapper.rideEntityToModel(rideFound);
	}

	private Driver getClosestDriver(double locationX, double locationY, List<Driver> drivers) {
		return drivers.stream()
			.min(Comparator.comparingDouble(driver -> getDistanceBetweenLocations(driver.getLocation(), locationX, locationY)))
			.orElse(null);
	}


}
