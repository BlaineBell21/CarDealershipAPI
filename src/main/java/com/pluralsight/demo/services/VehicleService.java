package com.pluralsight.demo.services;

import com.pluralsight.demo.models.Vehicle;
import com.pluralsight.demo.models.enums.VehicleStatus;
import com.pluralsight.demo.models.enums.VehicleType;
import com.pluralsight.demo.repositories.VehicleRepository;
import com.pluralsight.demo.utils.VehicleSpecs;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> searchVehicles(
            String vin,
            Integer minYear,
            Integer maxYear,
            String make,
            String model,
            VehicleType vehicleType,
            String color,
            Integer minOdometer,
            Integer maxOdometer,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            VehicleStatus vehicleStatus){

        Specification<Vehicle> spec = Specification.allOf();

        if(vin != null &&  !vin.isBlank()){
            spec = spec.and(VehicleSpecs.vinContains(vin));
        }

        if(minYear != null && maxYear != null) {
            spec = spec.and(VehicleSpecs.yearBetween(minYear, maxYear));
        }

        if(minYear != null){
            spec = spec.and(VehicleSpecs.yearGreaterThan(minYear));
        }

        if (maxYear != null){
            spec = spec.and(VehicleSpecs.yearLessThan(maxYear));
        }

        if(make != null && !make.isBlank()) {
            spec = spec.and(VehicleSpecs.makeContains(make));
        }

        if(model != null && !model.isBlank()) {
            spec = spec.and(VehicleSpecs.modelContains(model));
        }

        if (vehicleType != null && !vehicleType.getDisplayName().isBlank()) {
            spec = spec.and(VehicleSpecs.hasVehicleType(vehicleType));
        }

        if(color != null && !color.isBlank()) {
            spec = spec.and(VehicleSpecs.colorContains(color));
        }

        if(minOdometer != null && maxOdometer !=null) {
            spec = spec.and(VehicleSpecs.odometerBetween(minOdometer, maxOdometer));
        }

        if(minOdometer != null){
            spec = spec.and(VehicleSpecs.odometerGreaterThan(minOdometer));
        }

        if (maxOdometer != null){
            spec = spec.and(VehicleSpecs.odometerLessThan(maxOdometer));
        }

        if (minPrice != null && maxPrice != null) {
            spec =  spec.and(VehicleSpecs.priceBetween(minPrice, maxPrice));
        }

        if (minPrice != null) {
            spec = spec.and(VehicleSpecs.priceGreaterThan(minPrice));
        }

        if (maxPrice != null) {
            spec = spec.and(VehicleSpecs.priceLessThan(maxPrice));
        }

        if (vehicleStatus != null && !vehicleStatus.getDisplayName().isBlank()){
            spec = spec.and(VehicleSpecs.hasVehicleStatus(vehicleStatus));
        }

        return vehicleRepository.findAll(spec);
    }

    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }

    public Vehicle createVehicle(Vehicle vehicle){
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(Long id){
        vehicleRepository.deleteById(id);
    }
}
