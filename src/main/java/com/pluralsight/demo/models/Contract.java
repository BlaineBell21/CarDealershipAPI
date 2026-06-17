package com.pluralsight.demo.models;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String date;
    private String customerName;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicleSold;

    public Contract(String date, String customerName, Vehicle vehicleSold) {
        this.date = date;
        this.customerName = customerName;
        this.vehicleSold = vehicleSold;
    }

    public Contract() {

    }

    public Vehicle getVehicleSold() {
        return vehicleSold;
    }

    public void setVehicleSold(Vehicle vehicleSold) {
        this.vehicleSold = vehicleSold;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
