package com.example.matching.ride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import com.example.matching.driver.Driver;
import com.example.matching.driver.DriverRepository;
import com.example.matching.exception.MatchingException;
import com.example.matching.util.TestUtil;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.geo.Point;

@SpringBootTest
@AutoConfigureMockMvc
public class RideServiceTest {

	@InjectMocks
	private RideService rideService;

	@Mock
	private DriverRepository driverRepository;

	@Mock
	private RideRepository rideRepository;

	@Test
	void testCreateRideSuccess() {
		Driver driver = TestUtil.createDriver();
		driver.setAvailable(true);

		Driver driver2 = TestUtil.createDriver();
		driver2.setName("test2");
		driver2.setAvailable(false);
		driver2.setLocation(new Point(2.0, 2.0));

		when(driverRepository.findDriverByAvailable(anyBoolean())).thenReturn(List.of(driver, driver2));
		when(rideRepository.save(any(Ride.class))).thenReturn(TestUtil.createRide());
		when(driverRepository.save(any(Driver.class))).thenReturn(TestUtil.createDriver());

		RideModel ride = rideService.createRide(TestUtil.createRideModel());

		assertFalse(ride.isCompleted());
		assertFalse(ride.getDriver().isEmpty());
		// The closest driver
		assertEquals("test", ride.getDriver());
	}

	@Test
	void testCreateRideDriverNotFound() {
		when(driverRepository.findDriverByAvailable(anyBoolean())).thenReturn(List.of());

		MatchingException exception = assertThrows(MatchingException.class, () -> rideService.createRide(TestUtil.createRideModel()));

		assertEquals("Driver not found", exception.getMessage());
	}

	@Test
	void testUpdateRideSuccess() {
		Ride ride = TestUtil.createRide();
		Ride rideCompleted = TestUtil.createRide();
		rideCompleted.setCompleted(true);

		RideModel rideModel = TestUtil.createRideModel();
		rideModel.setDriver("test");

		Driver driver = TestUtil.createDriver();

		when(rideRepository.findById(any(UUID.class))).thenReturn(Optional.of(ride));
		when(driverRepository.findByName(anyString())).thenReturn(driver);
		when(rideRepository.save(any(Ride.class))).thenReturn(rideCompleted);
		when(driverRepository.save(any(Driver.class))).thenReturn(driver);

		RideModel finalRide = rideService.updateRide(rideModel, UUID.randomUUID());

		assertTrue(finalRide.isCompleted());
	}

	@Test
	void testUpdateRideRideNotFound() {
		RideModel rideModel = TestUtil.createRideModel();
		rideModel.setDriver("test");

		when(rideRepository.findById(any(UUID.class))).thenReturn(Optional.empty());

		MatchingException exception = assertThrows(MatchingException.class, () -> rideService.updateRide(rideModel, UUID.randomUUID()));

		assertEquals("Ride not found", exception.getMessage());
	}

	@Test
	void testUpdateRideDriverNotFound() {
		Ride ride = TestUtil.createRide();

		RideModel rideModel = TestUtil.createRideModel();
		rideModel.setDriver("test");

		when(rideRepository.findById(any(UUID.class))).thenReturn(Optional.of(ride));
		when(driverRepository.findByName(anyString())).thenReturn(null);

		MatchingException exception = assertThrows(MatchingException.class, () -> rideService.updateRide(rideModel, UUID.randomUUID()));

		assertEquals("Driver not found", exception.getMessage());
	}
}
