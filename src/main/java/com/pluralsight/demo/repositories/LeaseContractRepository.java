package com.pluralsight.demo.repositories;

import com.pluralsight.demo.models.LeaseContract;
import org.springframework.data.jpa.repository.JpaRepository;

import java.rmi.dgc.Lease;

public interface LeaseContractRepository extends JpaRepository<LeaseContract, Long> {
}
