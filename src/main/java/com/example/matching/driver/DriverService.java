package com.example.matching.driver;

import static com.example.matching.util.Helper.getDistanceBetweenLocations;

import com.example.matching.exception.MatchingException;
import com.example.matching.util.Mapper;
import java.util.Comparator;
import java.util.List;
import org.springframework.data.geo.Point;
import org.springframework.stereotype.Service;

@Service
public class DriverService {

	private final DriverRepository driverRepository;

	public DriverService(DriverRepository driverRepository) {
		this.driverRepository = driverRepository;
	}

	public DriverModel createDriver(DriverModel driverModel) {
		Driver driver = Mapper.driverModelEntity(driverModel);

		Driver driverFound = driverRepository.findByName(driver.getName());

		if (driverFound != null) {
			throw new MatchingException("Driver already exists");
		}

		driver = driverRepository.save(driver);

		return Mapper.driverEntityToModel(driver);
	}

	public DriverModel updateDriver(DriverModel driverModel, String name) {
		Driver driver = driverRepository.findByName(name);
		if (driver != null) {
			driver.setAvailable(driverModel.isAvailable());
			driver.setLocation(new Point(driverModel.getLocationX(), driverModel.getLocationY()));
			return Mapper.driverEntityToModel(driverRepository.save(driver));
		} else {
			throw new MatchingException("Driver not found");
		}
	}

	public List<DriverModel> getAllDrivers(double locationX, double locationY) {
		List<Driver> drivers = driverRepository.findAll().stream()
			.sorted(Comparator.comparingDouble(driver -> getDistanceBetweenLocations(driver.getLocation(), locationX, locationY))).toList();

		return drivers.stream().map(Mapper::driverEntityToModel).toList();
	}
}
