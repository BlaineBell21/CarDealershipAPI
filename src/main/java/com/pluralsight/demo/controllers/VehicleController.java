package com.pluralsight.demo.controllers;

import com.pluralsight.demo.models.Vehicle;
import com.pluralsight.demo.models.enums.VehicleStatus;
import com.pluralsight.demo.models.enums.VehicleType;
import com.pluralsight.demo.services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id){
        return vehicleService.getVehicleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Vehicle> searchVehicles(
            @RequestParam(required = false) String vin,
            @RequestParam(required = false) Integer minYear,
            @RequestParam(required = false) Integer maxYear,
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false)VehicleType vehicleType,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) Integer minOdometer,
            @RequestParam(required = false) Integer maxOdometer,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false)VehicleStatus vehicleStatus
            ){

        return vehicleService.searchVehicles(
                vin, minYear, maxYear, make, model, vehicleType,
                color, minOdometer, maxOdometer, minPrice, maxPrice, vehicleStatus);
    }

    @PostMapping Vehicle createVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.createVehicle(vehicle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

}
