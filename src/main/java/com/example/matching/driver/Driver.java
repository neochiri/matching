package com.example.matching.driver;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID;
import lombok.Data;
import org.springframework.data.geo.Point;

@Data
@Entity(name = "driver")
public class Driver {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column(name = "name")
	private String name;
	@Column(name = "available")
	private boolean available;
	@Column(name = "location")
	private Point location;
}
