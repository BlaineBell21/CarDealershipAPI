package com.pluralsight.demo.models;

import jakarta.persistence.*;


@Entity
@Table(name = "lease_contracts")
public class LeaseContract extends Contract{

    public LeaseContract(){
    }

    public LeaseContract(String date, String customerName, Vehicle vehicleSold) {
        super(date, customerName, vehicleSold);
    }

}
