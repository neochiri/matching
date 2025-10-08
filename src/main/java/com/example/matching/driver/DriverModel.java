package com.example.matching.driver;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverModel {

	@NotNull
	private String name;
	private boolean available;
	private double locationX;
	private double locationY;
}
