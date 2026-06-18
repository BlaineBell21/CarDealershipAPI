package com.pluralsight.demo.services;

import com.pluralsight.demo.models.SalesContract;
import com.pluralsight.demo.models.Vehicle;
import com.pluralsight.demo.models.enums.VehicleStatus;
import com.pluralsight.demo.repositories.SalesContractRepository;
import com.pluralsight.demo.repositories.VehicleRepository;
import com.pluralsight.demo.utils.DateUtils;

import java.time.LocalDate;

public class SalesContractService {

    private final SalesContractRepository salesContractRepository;
    private final VehicleRepository vehicleRepository;

    public SalesContractService(SalesContractRepository salesContractRepository, VehicleRepository vehicleRepository) {
        this.salesContractRepository = salesContractRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public SalesContract createSalesContract(Long vehicleId, String customerName){
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if (vehicle.getVehicleStatus().equals(VehicleStatus.SOLD)){
            throw new RuntimeException("Unavailable. Vehicle has already been sold/");
        }

        SalesContract salesContract = new SalesContract(true,DateUtils.currentDate(), customerName, vehicle);


    }
}
