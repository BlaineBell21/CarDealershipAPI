package com.pluralsight.demo.utils;

import com.pluralsight.demo.models.Vehicle;
import org.springframework.data.jpa.domain.Specification;

/* todo
vin
year
make
model - done
color
odometer
price
 */

public class VehicleSpecs {

    public static Specification<Vehicle> modelContains(String model){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("model")),
                        "%" + model.toLowerCase() + "%");
    }
}
