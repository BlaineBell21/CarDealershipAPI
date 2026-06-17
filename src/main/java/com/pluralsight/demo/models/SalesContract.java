package com.pluralsight.demo.models;

import jakarta.persistence.*;

@Entity
@Table(name = "sales_contracts")
public class SalesContract extends Contract{

    private  boolean isFinanced;

    public SalesContract(boolean isFinanced, String date, String customerName, Vehicle vehicleSold) {
        super(date, customerName, vehicleSold);
        this.isFinanced = isFinanced;
    }

    public SalesContract() {

    }
}
