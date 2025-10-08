package com.example.matching.driver;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/driver")
@Tag(name = "Driver API", description = "Driver API documentation.")
public class DriverController {

	private final DriverService driverService;

	public DriverController(DriverService driverService) {
		this.driverService = driverService;
	}

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(summary = "Create a driver", description = "Returns a created driver")
	public ResponseEntity<DriverModel> createDriver(@RequestBody @Valid DriverModel driverModel) {
		DriverModel driver = driverService.createDriver(driverModel);
		return ResponseEntity.ok(driver);
	}

	@PutMapping(value = "/{name}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(summary = "Update a driver", description = "Returns an updated driver")
	public ResponseEntity<DriverModel> updateDriver(@RequestBody DriverModel driverModel, @PathVariable String name) {
		DriverModel driver = driverService.updateDriver(driverModel, name);
		return ResponseEntity.ok(driver);
	}

	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(summary = "List drivers", description = "Returns all drivers closest to the given locations")
	public ResponseEntity<List<DriverModel>> getDrivers(@RequestParam double locationX, @RequestParam double locationY) {
		List<DriverModel> drivers = driverService.getAllDrivers(locationX, locationY);
		return ResponseEntity.ok(drivers);
	}
}
