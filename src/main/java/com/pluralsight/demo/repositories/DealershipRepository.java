package com.pluralsight.demo.repositories;

import com.pluralsight.demo.models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealershipRepository extends JpaRepository<Dealership, Long> {
}
