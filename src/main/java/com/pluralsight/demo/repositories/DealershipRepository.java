package com.pluralsight.demo.repositories;

import com.pluralsight.demo.models.Dealership;
import com.pluralsight.demo.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DealershipRepository extends
        JpaRepository<Dealership, Long>,
        JpaSpecificationExecutor<Dealership> {
}
