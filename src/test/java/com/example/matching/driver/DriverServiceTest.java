package com.example.matching.driver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.util.AssertionErrors.assertNotNull;

import com.example.matching.exception.MatchingException;
import com.example.matching.util.TestUtil;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.geo.Point;

@SpringBootTest
@AutoConfigureMockMvc
class DriverServiceTest {

	@InjectMocks
	private DriverService driverService;

	@Mock
	private DriverRepository driverRepository;

	@Test
	void testCreateDriverSuccess() {
		when(driverRepository.save(any(Driver.class))).thenReturn(TestUtil.createDriver());
		when(driverRepository.findByName(anyString())).thenReturn(null);
		DriverModel driverModel = driverService.createDriver(new DriverModel("name", false,  1.0, 1.0));

		assertNotNull("Driver is null", driverModel);
		assertSame(false, driverModel.isAvailable());
		assertEquals(1.0, driverModel.getLocationX());
		assertEquals(1.0, driverModel.getLocationY());
	}

	@Test
	void testCreateDriverExistingDriver() {
		when(driverRepository.save(any(Driver.class))).thenReturn(TestUtil.createDriver());
		when(driverRepository.findByName(anyString())).thenReturn(new Driver());

		MatchingException exception = assertThrows(
			MatchingException.class, () -> driverService.createDriver(new DriverModel("name", false,  1.0, 1.0)));

		assertEquals("Driver already exists", exception.getMessage());
	}

	@Test
	void testUpdateDriverSuccess() {
		Driver driver = TestUtil.createDriver();
		driver.setAvailable(true);
		when(driverRepository.save(any(Driver.class))).thenReturn(driver);
		when(driverRepository.findByName(anyString())).thenReturn(driver);

		DriverModel driverModel = driverService.updateDriver(new DriverModel("name", true, 1.0, 1.0), "test");

		assertNotNull("Driver is null", driverModel);
		assertSame(true, driverModel.isAvailable());
		assertEquals(1.0, driverModel.getLocationX());
		assertEquals(1.0, driverModel.getLocationY());
	}

	@Test
	void testUpdateDriverNotFound() {
		Driver driver = TestUtil.createDriver();
		driver.setAvailable(true);
		when(driverRepository.save(any(Driver.class))).thenReturn(driver);
		when(driverRepository.findByName(anyString())).thenReturn(null);

		MatchingException exception = assertThrows(MatchingException.class, () -> driverService.updateDriver(new DriverModel("name", true, 1.0, 1.0), "test"));
		assertEquals("Driver not found", exception.getMessage());
	}

	@Test
	void testGetDriverSuccess() {
		Driver driver = TestUtil.createDriver();
		driver.setName("test");
		driver.setLocation(new Point(1.0, 1.0));

		Driver driver2 = TestUtil.createDriver();
		driver2.setName("test2");
		driver2.setLocation(new Point(4.0, 5.0));

		Driver driver3 = TestUtil.createDriver();
		driver3.setName("test3");
		driver3.setLocation(new Point(3.0, 1.0));

		when(driverRepository.findAll()).thenReturn(List.of(driver, driver2, driver3));

		List<DriverModel> drivers = driverService.getAllDrivers(0.1, 0.1);

		//First driver in the list
		assertEquals("test", drivers.getFirst().getName());

		//Second driver in the list
		assertEquals("test3", drivers.get(1).getName());

		//Last driver in the list
		assertEquals("test2", drivers.getLast().getName());
	}
}
