package com.pluralsight.demo.utils;

import com.pluralsight.demo.models.Vehicle;
import com.pluralsight.demo.models.enums.VehicleStatus;
import com.pluralsight.demo.models.enums.VehicleType;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

/* todo
vin string - done
year localdate - done
make string - done
model string - done
vehicleType VehicleType - done
color string - done
odometer int - done
price bigdecimal - done
 */

public class VehicleSpecs {

    public static Specification<Vehicle> vinContains(String vin){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("vin")),
                        "%" + vin.toLowerCase() + "%");
    }

    public static Specification<Vehicle> yearBetween(Integer minYear, Integer maxYear){
        return (table, query, criteria) ->
                criteria.between(table.get("year"), minYear, maxYear);
    }

    public static Specification<Vehicle> yearGreaterThan(Integer minYear){
        return(table, query, criteria) ->
                criteria.greaterThanOrEqualTo(table.get("year"), minYear);
    }

    public static Specification<Vehicle> yearLessThan(Integer maxYear){
        return(table, query, criteria) ->
                criteria.lessThanOrEqualTo(table.get("year"), maxYear);
    }

    public static Specification<Vehicle> makeContains(String make){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("make")),
                        "%" + make.toLowerCase() + "%");
    }

    public static Specification<Vehicle> modelContains(String model){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("model")),
                        "%" + model.toLowerCase() + "%");
    }

    public static Specification<Vehicle> hasVehicleType(VehicleType vehicleType){
        return(table, query, criteria) ->
                criteria.equal(table.get("vehicle_type"), vehicleType);
    }

    public static Specification<Vehicle> colorContains(String color){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("color")),
                        "%" + color.toLowerCase() + "%");
    }

    public static Specification<Vehicle> odometerBetween(Integer minOdometer, Integer maxOdometer){
        return (table, query, criteria) ->
                criteria.between(table.get("odometer"), minOdometer, maxOdometer);
    }

    public static Specification<Vehicle> odometerGreaterThan(Integer minOdometer){
        return(table, query, criteria) ->
                criteria.greaterThanOrEqualTo(table.get("odometer"), minOdometer);
    }

    public static Specification<Vehicle> odometerLessThan(Integer maxOdometer){
        return(table, query, criteria) ->
                criteria.lessThanOrEqualTo(table.get("odometer"), maxOdometer);
    }

    public static Specification<Vehicle> priceBetween(BigDecimal minPrice, BigDecimal maxPrice){
        return (table, query, criteria) ->
                criteria.between(table.get("price"), minPrice, maxPrice);
    }

    public static Specification<Vehicle> priceGreaterThan(BigDecimal minPrice){
        return(table, query, criteria) ->
                criteria.greaterThanOrEqualTo(table.get("price"), minPrice);
    }

    public static Specification<Vehicle> priceLessThan(BigDecimal maxPrice){
        return(table, query, criteria) ->
                criteria.lessThanOrEqualTo(table.get("price"), maxPrice);
    }

    public static Specification<Vehicle> hasVehicleStatus(VehicleStatus vehicleStatus){
        return(table, query, criteria) ->
                criteria.equal(table.get("vehicle_status"), vehicleStatus);
    }
}
