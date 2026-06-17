package com.pluralsight.demo.repositories;

import com.pluralsight.demo.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
