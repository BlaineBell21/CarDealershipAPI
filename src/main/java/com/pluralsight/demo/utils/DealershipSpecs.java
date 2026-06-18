package com.pluralsight.demo.utils;

import com.pluralsight.demo.models.Dealership;
import org.springframework.data.jpa.domain.Specification;

public class DealershipSpecs {

    public static Specification<Dealership> nameContains(String name){
        return(table, query, criteria) ->
              criteria.like(criteria.lower(table.get("name")),
                      "%" + name.toLowerCase() + "%");
    }

    public static Specification<Dealership> addressContains(String address){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("address")),
                        "%" + address.toLowerCase() + "%");
    }

    public static Specification<Dealership> phoneContains(String phone){
        return(table, query, criteria) ->
                criteria.like(criteria.lower(table.get("phone")),
                        "%" + phone.toLowerCase() + "%");
    }
}
