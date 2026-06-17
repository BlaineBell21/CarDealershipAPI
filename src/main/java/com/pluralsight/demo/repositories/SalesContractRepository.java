package com.pluralsight.demo.repositories;

import com.pluralsight.demo.models.SalesContract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalesContractRepository extends JpaRepository<SalesContract, Long> {
}
